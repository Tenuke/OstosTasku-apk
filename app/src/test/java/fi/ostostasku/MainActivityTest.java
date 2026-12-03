package fi.ostostasku;

import android.app.AlertDialog;
import android.view.*;
import android.widget.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.robolectric.*;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowAlertDialog;
import static org.junit.Assert.*;

@RunWith(RobolectricTestRunner.class) @Config(sdk=33)
public class MainActivityTest {
    ActivityController<MainActivity> controller; MainActivity activity;
    @Before public void setup() {
        RuntimeEnvironment.getApplication().deleteDatabase("shopping.db");
        RuntimeEnvironment.getApplication().getSharedPreferences("settings",0).edit().clear().commit();
        controller=Robolectric.buildActivity(MainActivity.class).setup();activity=controller.get();
    }
    @After public void close() { controller.pause().stop().destroy(); }
    View find(View view, String label) {
        if(view instanceof TextView && ((TextView)view).getText().toString().equals(label)) return view;
        if(view instanceof ViewGroup) for(int i=0;i<((ViewGroup)view).getChildCount();i++) { View found=find(((ViewGroup)view).getChildAt(i),label);if(found!=null)return found; }
        return null;
    }
    EditText body(View view) {
        if(view instanceof EditText && ((EditText)view).getHint().toString().startsWith("Maitoa"))return (EditText)view;
        if(view instanceof ViewGroup)for(int i=0;i<((ViewGroup)view).getChildCount();i++){EditText found=body(((ViewGroup)view).getChildAt(i));if(found!=null)return found;}return null;
    }
    @Test public void createNoteThroughDialogAndReopenActivity() {
        find(activity.getWindow().getDecorView(),"＋ Uusi ostoslista").performClick();
        org.robolectric.shadows.ShadowLooper.idleMainLooper();
        AlertDialog dialog=ShadowAlertDialog.getLatestAlertDialog();assertNotNull(dialog);
        body(dialog.getWindow().getDecorView()).setText("Kahvia\nBanaaneja");dialog.getButton(-1).performClick();
        assertNotNull(find(activity.getWindow().getDecorView(),"Kahvia\nBanaaneja"));
        controller.recreate();activity=controller.get();
        assertNotNull(find(activity.getWindow().getDecorView(),"Kahvia\nBanaaneja"));
    }
    @Test public void emptyNoteDoesNotSaveAndSettingsOpen() {
        find(activity.getWindow().getDecorView(),"＋ Uusi ostoslista").performClick();
        org.robolectric.shadows.ShadowLooper.idleMainLooper();
        AlertDialog dialog=ShadowAlertDialog.getLatestAlertDialog();dialog.getButton(-1).performClick();
        assertTrue(dialog.isShowing());assertNotNull(body(dialog.getWindow().getDecorView()).getError());dialog.getButton(-2).performClick();
        openMenuItem(1); assertTrue(ShadowAlertDialog.getLatestAlertDialog().isShowing());
    }
    void openMenuItem(int id) {
        find(activity.getWindow().getDecorView(),"Valikko").performClick();
        org.robolectric.shadows.ShadowPopupMenu.getLatestPopupMenu().getMenu().performIdentifierAction(id,0);
        org.robolectric.shadows.ShadowLooper.idleMainLooper();
    }
    @Test public void menuAndAboutDisplaySameVersionAndLicensesReturnToAbout() {
        String version="Versio "+BuildConfig.VERSION_NAME+" (koonti "+BuildConfig.VERSION_CODE+")";
        assertNotNull(find(activity.getWindow().getDecorView(),version));
        find(activity.getWindow().getDecorView(),"Valikko").performClick();
        android.widget.PopupMenu menu=org.robolectric.shadows.ShadowPopupMenu.getLatestPopupMenu();
        assertEquals(version,menu.getMenu().findItem(3).getTitle());assertFalse(menu.getMenu().findItem(3).isEnabled());
        menu.getMenu().performIdentifierAction(2,0);
        org.robolectric.shadows.ShadowLooper.idleMainLooper();
        AlertDialog about=ShadowAlertDialog.getLatestAlertDialog();
        assertNotNull(find(about.getWindow().getDecorView(),version));
        assertNotNull(find(about.getWindow().getDecorView(),"Mikko Nurmesniemi"));
        find(about.getWindow().getDecorView(),"Näytä teknologia- ja lisenssitiedot").performClick();
        AlertDialog licenses=ShadowAlertDialog.getLatestAlertDialog(); assertNotSame(about,licenses);
        assertTrue(hasText(licenses.getWindow().getDecorView(),"Kotlin Standard Library 2.2.10"));
        assertTrue(hasText(licenses.getWindow().getDecorView(),"END OF TERMS AND CONDITIONS"));
        licenses.getButton(-1).performClick(); org.robolectric.shadows.ShadowLooper.idleMainLooper();assertTrue(about.isShowing());
    }
    boolean hasText(View view,String part) {
        if(view instanceof TextView && ((TextView)view).getText().toString().contains(part))return true;
        if(view instanceof ViewGroup)for(int i=0;i<((ViewGroup)view).getChildCount();i++)if(hasText(((ViewGroup)view).getChildAt(i),part))return true;
        return false;
    }
    @Test public void feedbackOpensEmailWithVersionAndNoShoppingData() {
        openMenuItem(2);
        AlertDialog about=ShadowAlertDialog.getLatestAlertDialog();
        assertNotNull(find(about.getWindow().getDecorView(),"PalauteTasku@gmail.com"));
        find(about.getWindow().getDecorView(),"Lähetä sähköpostia").performClick();
        org.robolectric.shadows.ShadowActivity shadow=org.robolectric.shadow.api.Shadow.extract(activity);
        android.content.Intent intent=shadow.getNextStartedActivity();
        assertEquals(android.content.Intent.ACTION_SENDTO,intent.getAction());
        String uri=android.net.Uri.decode(intent.getData().toString());
        assertTrue(uri.startsWith("mailto:PalauteTasku@gmail.com?subject="));
        assertTrue(uri.contains("Versio "+BuildConfig.VERSION_NAME+" (koonti "+BuildConfig.VERSION_CODE+")"));
        assertFalse(uri.contains("body=")); assertNull(intent.getExtras());
    }
}
