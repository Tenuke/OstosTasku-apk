package fi.ostostasku;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import java.util.*;

final class Store extends SQLiteOpenHelper {
    static final class Note {
        long id, created, archived; String title, body; boolean keep;
    }
    Store(Context context) { super(context, "shopping.db", null, 1); }
    public void onCreate(SQLiteDatabase db) { db.execSQL("CREATE TABLE notes (id INTEGER PRIMARY KEY, title TEXT NOT NULL, body TEXT NOT NULL, created INTEGER NOT NULL, archived INTEGER NOT NULL DEFAULT 0, keep INTEGER NOT NULL DEFAULT 0)"); }
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { throw new IllegalStateException("Unsupported database version"); }
    List<Note> notes(boolean archive) {
        List<Note> result = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("notes", null, archive ? "archived > 0" : "archived = 0", null, null, null, "created DESC, id DESC")) {
            while(c.moveToNext()) { Note n = new Note(); n.id=c.getLong(0); n.title=c.getString(1); n.body=c.getString(2); n.created=c.getLong(3); n.archived=c.getLong(4); n.keep=c.getInt(5)!=0; result.add(n); }
        }
        return result;
    }
    void save(Note n) {
        ContentValues v=new ContentValues(); v.put("title",n.title); v.put("body",n.body); v.put("keep",n.keep ? 1 : 0);
        if(n.id==0) { n.created=System.currentTimeMillis(); v.put("created",n.created); n.id=getWritableDatabase().insertOrThrow("notes",null,v); }
        else getWritableDatabase().update("notes",v,"id=?",new String[]{""+n.id});
    }
    void delete(Note n) { getWritableDatabase().delete("notes","id=?",new String[]{""+n.id}); }
    void archive(Note n, boolean archive) {
        ContentValues v=new ContentValues(); v.put("archived",archive ? System.currentTimeMillis() : 0);
        if(!archive) v.put("created",System.currentTimeMillis());
        getWritableDatabase().update("notes",v,"id=?",new String[]{""+n.id});
    }
    void maintain(long now, long archiveHours, boolean cleanup, long retentionDays) {
        SQLiteDatabase db=getWritableDatabase(); db.beginTransaction();
        try {
            // Use the logical expiry time so a long absence also cleans genuinely old archives.
            db.execSQL("UPDATE notes SET archived=created+? WHERE archived=0 AND created<=?",new Object[]{archiveHours*3600000L,now-archiveHours*3600000L});
            if(cleanup) db.delete("notes","archived>0 AND archived<=? AND keep=0",new String[]{""+(now-retentionDays*86400000L)});
            db.setTransactionSuccessful();
        } finally { db.endTransaction(); }
    }
}
