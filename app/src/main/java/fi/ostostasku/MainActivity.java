package fi.ostostasku;

import android.app.*;
import android.os.Bundle;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;
import java.text.DateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private Store store; private SharedPreferences prefs; private LinearLayout root, content; private boolean archive;
    private final int ink=Color.rgb(30,48,38);
    private int dp(int n) { return Math.round(n*getResources().getDisplayMetrics().density); }
    @Override public void onCreate(Bundle b) { super.onCreate(b); store=new Store(this); prefs=getSharedPreferences("settings",MODE_PRIVATE); if(b!=null) archive=b.getBoolean("archive"); }
    @Override protected void onResume() { super.onResume(); maintain(); show(); }
    @Override protected void onSaveInstanceState(Bundle b) { super.onSaveInstanceState(b); b.putBoolean("archive",archive); }
    @Override protected void onDestroy() { store.close(); super.onDestroy(); }
    private void maintain() { store.maintain(System.currentTimeMillis(),prefs.getLong("hours",12),prefs.getBoolean("cleanup",false),prefs.getLong("days",30)); }
    private LinearLayout column() { LinearLayout l=new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l; }
    private TextView text(String s,int size) { TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(ink); return t; }
    private Button button(String s,Runnable action) { Button b=new Button(this); b.setText(s); b.setAllCaps(false); b.setMinHeight(dp(48)); b.setOnClickListener(v->action.run()); return b; }
    private void show() {
        root=column(); root.setPadding(dp(20),dp(10),dp(20),0); root.setBackgroundColor(Color.rgb(245,247,241));
        root.setOnApplyWindowInsetsListener((v,insets)-> { if(android.os.Build.VERSION.SDK_INT>=30) { android.graphics.Insets bars=insets.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.ime()); v.setPadding(dp(20)+bars.left,bars.top+dp(10),dp(20)+bars.right,bars.bottom); } else {v.setPadding(dp(20)+insets.getSystemWindowInsetLeft(),insets.getSystemWindowInsetTop()+dp(10),dp(20)+insets.getSystemWindowInsetRight(),insets.getSystemWindowInsetBottom());} return insets; });
        setContentView(root); root.requestApplyInsets();
        LinearLayout header=new LinearLayout(this); header.setGravity(Gravity.CENTER_VERTICAL);
        TextView title=text("OstosTasku",30); title.setTypeface(null,Typeface.BOLD); header.addView(title,new LinearLayout.LayoutParams(0,-2,1)); Button menuButton=button("Valikko",()->{}); menuButton.setOnClickListener(v->showMenu(menuButton)); header.addView(menuButton); root.addView(header);
        TextView sub=text("Kauppalappusi, tallessa omassa puhelimessa",14); sub.setPadding(0,0,0,dp(14)); root.addView(sub);
        root.addView(text(versionLabel(),12));
        LinearLayout tabs=new LinearLayout(this); tabs.addView(button(archive?"Ostoslistat":"● Ostoslistat",()->{archive=false;maintain();show();}),new LinearLayout.LayoutParams(0,-2,1)); tabs.addView(button(archive?"● Arkisto":"Arkisto",()->{archive=true;maintain();show();}),new LinearLayout.LayoutParams(0,-2,1)); root.addView(tabs);
        if(!archive) root.addView(button("＋ Uusi ostoslista",()->edit(new Store.Note())));
        ScrollView scroll=new ScrollView(this); content=column(); scroll.addView(content); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        List<Store.Note> notes=store.notes(archive);
        if(notes.isEmpty()) { TextView empty=text(archive?"Arkisto on tyhjä.\nVanhat listat siirtyvät tänne automaattisesti.":"Mitä kaupasta tarvitaan?\nLuo lista ja kirjoita ostokset omille riveilleen.",18); empty.setPadding(dp(8),dp(40),dp(8),dp(24)); content.addView(empty); }
        for(Store.Note n:notes) card(n);
    }
    private String versionLabel() {
        return "Versio "+BuildConfig.VERSION_NAME+" (koonti "+BuildConfig.VERSION_CODE+")";
    }

    private void showMenu(View anchor) {
        PopupMenu menu=new PopupMenu(this,anchor);
        menu.getMenu().add(0,1,0,"Asetukset");
        menu.getMenu().add(0,2,1,"Tietoja sovelluksesta");
        menu.getMenu().add(0,3,2,versionLabel()).setEnabled(false);
        menu.setOnMenuItemClickListener(item->{
            if(item.getItemId()==1) { settings(); return true; }
            if(item.getItemId()==2) { about(); return true; }
            return false;
        });
        menu.show();
    }

    private void about() {
        LinearLayout box=column(); box.setPadding(dp(24),dp(8),dp(24),dp(16));
        TextView title=text("OstosTasku",26); title.setTypeface(null,Typeface.BOLD); box.addView(title);
        box.addView(text(versionLabel(),16));
        aboutParagraph(box,"OstosTasku auttaa kirjoittamaan kauppalistan nopeasti ja pitää vanhat listat tallessa arkistossa. Arkistointi ja valinnainen automaattinen poisto tarkistetaan sovellukseen palatessa.");
        aboutParagraph(box,"OstosTaskua kehitetään käyttökokemusten, käyttäjäpalautteen ja ominaisuuspyyntöjen pohjalta.");
        aboutHeading(box,"Tekijä");
        TextView author=text("Mikko Nurmesniemi",16); author.setTextIsSelectable(true); box.addView(author);
        aboutHeading(box,"Palaute ja kehitysideat");
        aboutParagraph(box,"Onko mielessäsi parannus tai huomasitko ongelman? Lähetä palautetta ja auta kehittämään OstosTaskua.");
        box.addView(button("Lähetä sähköpostia",this::openFeedback));
        TextView email=text("PalauteTasku@gmail.com",16); email.setTextIsSelectable(true); box.addView(email);
        aboutHeading(box,"Tietojen tallennus");
        aboutParagraph(box,"Listat ja asetukset tallennetaan omaan puhelimeen. Sovellus ei tarvitse käyttäjätiliä, verkkoyhteyttä eikä taustapalvelua. Sovelluksen poistaminen tai sen tietojen tyhjentäminen poistaa myös listat. Tässä versiossa ei ole varmuuskopiointia.");
        aboutHeading(box,"Teknologiat ja lisenssit");
        aboutParagraph(box,"Sovellus käyttää Androidin omia käyttöliittymätoimintoja ja SQLite-tietokantaa.");
        box.addView(button("Näytä teknologia- ja lisenssitiedot",this::licenses));
        aboutParagraph(box,"Kehitetty OpenAI Codexin avustuksella.");
        ScrollView scroll=new ScrollView(this); scroll.addView(box);
        new AlertDialog.Builder(this).setTitle("Tietoja sovelluksesta").setView(scroll).setPositiveButton("Sulje",null).show();
    }

    private void aboutHeading(LinearLayout box,String label) {
        TextView heading=text(label,18); heading.setTypeface(null,Typeface.BOLD); heading.setPadding(0,dp(18),0,dp(6)); box.addView(heading);
    }

    private void aboutParagraph(LinearLayout box,String value) {
        TextView paragraph=text(value,16); paragraph.setPadding(0,dp(8),0,0); box.addView(paragraph);
    }

    private void licenses() {
        String licenseText;
        try(java.io.InputStream stream=getAssets().open("third-party-notices.txt")) {
            java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream(); byte[] buffer=new byte[4096]; int count;
            while((count=stream.read(buffer))!=-1) bytes.write(buffer,0,count);
            licenseText=bytes.toString("UTF-8");
        } catch(java.io.IOException e) { licenseText="Lisenssitietojen avaaminen epäonnistui. Sulje näkymä ja yritä uudelleen."; }
        TextView notices=text(licenseText,16);
        notices.setTextIsSelectable(true); notices.setPadding(dp(24),dp(8),dp(24),dp(16)); ScrollView scroll=new ScrollView(this); scroll.addView(notices);
        new AlertDialog.Builder(this).setTitle("Teknologiat ja lisenssit").setView(scroll).setPositiveButton("Takaisin",null).show();
    }

    private void openFeedback() {
        android.net.Uri uri=android.net.Uri.parse("mailto:PalauteTasku@gmail.com?subject="+android.net.Uri.encode("OstosTasku – palaute ("+versionLabel()+")"));
        try { startActivity(new Intent(Intent.ACTION_SENDTO,uri)); }
        catch(ActivityNotFoundException|SecurityException e) { new AlertDialog.Builder(this).setTitle("Palaute ja kehitysideat").setMessage("Sähköpostisovellusta ei voitu avata. Voit kopioida osoitteen tietosivulta: PalauteTasku@gmail.com").setPositiveButton("Sulje",null).show(); }
    }

    private void card(Store.Note n) {
        LinearLayout card=column(); card.setPadding(dp(16),dp(12),dp(16),dp(12)); GradientDrawable bg=new GradientDrawable(); bg.setColor(Color.WHITE); bg.setCornerRadius(dp(18)); card.setBackground(bg);
        LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2); cp.setMargins(0,dp(12),0,dp(4)); content.addView(card,cp);
        TextView title=text(n.title.isEmpty()?"Ostoslista":n.title,21); title.setTypeface(null,Typeface.BOLD); card.addView(title);
        String date=DateFormat.getDateTimeInstance(DateFormat.SHORT,DateFormat.SHORT).format(new Date(n.created));
        card.addView(text("Luotu "+date+(n.keep?"  ·  Säilytä":""),12));
        if(!n.body.isEmpty()) { TextView body=text(n.body,18); body.setPadding(0,dp(12),0,dp(12)); card.addView(body); }
        title.setOnClickListener(v->edit(n));
        LinearLayout actions=new LinearLayout(this); actions.addView(button("Muokkaa",()->edit(n)),new LinearLayout.LayoutParams(0,-2,1));
        actions.addView(button(archive?"Palauta":"Arkistoi",()->{store.archive(n,!archive);show();}),new LinearLayout.LayoutParams(0,-2,1));
        ImageButton trash=new ImageButton(this); trash.setImageResource(android.R.drawable.ic_menu_delete); trash.setContentDescription("Poista lista "+(n.title.isEmpty()?"Ostoslista":n.title)); trash.setBackgroundColor(Color.TRANSPARENT); trash.setOnClickListener(v->new AlertDialog.Builder(this).setTitle("Poistetaanko lista?").setMessage("Lista poistetaan pysyvästi."+(n.keep?" Myös Säilytä-merkinnällä suojatun listan voi poistaa käsin.":"")).setNegativeButton("Peruuta",null).setPositiveButton("Poista",(d,w)->{store.delete(n);show();}).show()); actions.addView(trash,new LinearLayout.LayoutParams(dp(48),dp(48))); card.addView(actions);
    }
    private EditText field(String hint,String value,boolean multiline) { EditText e=new EditText(this); e.setHint(hint); e.setText(value); e.setTextSize(18); e.setInputType(android.text.InputType.TYPE_CLASS_TEXT|(multiline?android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE|android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES:android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES)); if(multiline) {e.setMinLines(6);e.setGravity(Gravity.TOP);} return e; }
    private void edit(Store.Note n) {
        LinearLayout box=column(); box.setPadding(dp(20),0,dp(20),0);
        EditText title=field("Listan nimi (valinnainen)",n.title==null?"":n.title,false), body=field("Maitoa\nLeipää\nOmenoita",n.body==null?"":n.body,true);
        CheckBox keep=new CheckBox(this); keep.setText(R.string.keep_note); keep.setChecked(n.keep); box.addView(title);box.addView(body);box.addView(keep);
        TextView info=text("Arkistointi lasketaan luontiajasta. Muokkaaminen ei siirrä määräaikaa.",13);box.addView(info);
        ScrollView scroll=new ScrollView(this);scroll.addView(box);
        AlertDialog dialog=new AlertDialog.Builder(this).setTitle(n.id==0?"Uusi ostoslista":"Muokkaa listaa").setView(scroll).setNegativeButton("Peruuta",null).setPositiveButton("Tallenna",null).create();
        dialog.setOnShowListener(v->{ dialog.getButton(-1).setOnClickListener(w->{ if(title.getText().toString().trim().isEmpty()&&body.getText().toString().trim().isEmpty()) {body.setError("Kirjoita ostoksia tai listan nimi");return;} n.title=title.getText().toString().trim();n.body=body.getText().toString().trim();n.keep=keep.isChecked();store.save(n);dialog.dismiss();maintain();show(); }); if(n.id==0) {body.requestFocus();dialog.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);}});
        dialog.show();
    }
    private void settings() {
        LinearLayout box=column();box.setPadding(dp(24),dp(8),dp(24),dp(8));
        box.addView(text("Arkistoi lista luomisesta (tuntia)",16)); EditText hours=field("12",""+prefs.getLong("hours",12),false);hours.setInputType(2);box.addView(hours);
        CheckBox cleanup=new CheckBox(this);cleanup.setText(R.string.cleanup_archive);cleanup.setChecked(prefs.getBoolean("cleanup",false));box.addView(cleanup);
        box.addView(text("Poista, kun arkistoinnista on kulunut (päivää)",16)); EditText days=field("30",""+prefs.getLong("days",30),false);days.setInputType(2);box.addView(days);
        box.addView(text("Tarkistus tehdään sovellukseen palatessa. Säilytä-merkityt listat jätetään aina automaattisen poiston ulkopuolelle.\n\nLyhyempi säilytysaika voi poistaa vanhat listat heti asetusten tallentamisen jälkeen. Palautettu lista saa uuden luontiajan.",14));
        ScrollView scroll=new ScrollView(this);scroll.addView(box);
        AlertDialog d=new AlertDialog.Builder(this).setTitle("Asetukset").setView(scroll).setNegativeButton("Peruuta",null).setPositiveButton("Tallenna",null).create();
        d.setOnShowListener(v->d.getButton(-1).setOnClickListener(w->{long h,daysValue;try {h=Long.parseLong(hours.getText().toString());if(h<1||h>87600)throw new NumberFormatException();}catch(NumberFormatException e){hours.setError("Anna 1–87600 tuntia");return;}try {daysValue=Long.parseLong(days.getText().toString());if(daysValue<1||daysValue>36500)throw new NumberFormatException();}catch(NumberFormatException e){days.setError("Anna 1–36500 päivää");return;}prefs.edit().putLong("hours",h).putLong("days",daysValue).putBoolean("cleanup",cleanup.isChecked()).apply();d.dismiss();maintain();show();}));d.show();
    }
}
