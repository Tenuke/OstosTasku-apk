package fi.ostostasku;

import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.annotation.Config;
import android.content.ContentValues;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class) @Config(sdk=33, manifest=Config.NONE)
public class StoreTest {
    Store store; final long hour=3600000L, day=86400000L, now=2000*86400000L;
    @Before public void setup() { RuntimeEnvironment.getApplication().deleteDatabase("shopping.db"); store=new Store(RuntimeEnvironment.getApplication()); }
    @After public void close() { store.close(); }
    Store.Note note(long created, boolean keep) {
        Store.Note n=new Store.Note();n.title="Kauppaan";n.body="Maito\nLeipä";n.keep=keep;store.save(n);
        ContentValues v=new ContentValues();v.put("created",created);store.getWritableDatabase().update("notes",v,"id=?",new String[]{""+n.id});return n;
    }
    @Test public void archiveAtExactBoundaryAndKeepRecentActive() {
        note(now-12*hour,false);note(now-12*hour+1,false);
        store.maintain(now,12,false,30);
        assertEquals(1,store.notes(false).size());assertEquals(1,store.notes(true).size());assertEquals(now,store.notes(true).get(0).archived);
    }
    @Test public void longAbsenceDeletesOnlyUnprotectedExpiredNotes() {
        Store.Note protectedNote=note(now-40*day,true);note(now-40*day,false);note(now-20*day,false);
        store.maintain(now,12,true,30);
        assertEquals(0,store.notes(false).size());assertEquals(2,store.notes(true).size());
        assertTrue(store.notes(true).stream().anyMatch(n->n.id==protectedNote.id&&n.keep));
        store.maintain(now,12,true,30);assertEquals(2,store.notes(true).size());
    }
    @Test public void cleanupDisabledPreservesOldNotes() {
        note(now-100*day,false);store.maintain(now,12,false,1);assertEquals(1,store.notes(true).size());
    }
    @Test public void editingPreservesAgeAndProtectionCanBeRemoved() {
        Store.Note n=note(now-50*day,true);n.body="Lisää ostoksia";store.save(n);
        store.maintain(now,12,true,30);assertEquals(1,store.notes(true).size());
        n.keep=false;store.save(n);store.maintain(now,12,true,30);assertTrue(store.notes(true).isEmpty());
    }
    @Test public void manualDeleteWorksForProtectedAndRestoreResetsAge() {
        Store.Note n=note(now-50*day,true);store.maintain(now,12,false,30);store.archive(n,false);
        assertEquals(1,store.notes(false).size());assertTrue(store.notes(false).get(0).created>now);
        store.delete(n);assertTrue(store.notes(false).isEmpty());
    }
    @Test public void cleanupUsesArchiveAgeAndExactBoundary() {
        note(now-30*day-12*hour,false);note(now-30*day-12*hour+1,false);
        store.maintain(now,12,true,30);assertEquals(1,store.notes(true).size());
    }
    @Test public void databaseReopenPreservesTextAndProtection() {
        Store.Note n=note(now,true);store.close();store=new Store(RuntimeEnvironment.getApplication());
        assertEquals(n.id,store.notes(false).get(0).id);assertEquals("Maito\nLeipä",store.notes(false).get(0).body);assertTrue(store.notes(false).get(0).keep);
    }
}
