# Kehitysloki

## 1.0 (koonti 4) – 3.12.2026

- Vaihdettu sovelluskuvakkeeksi käyttäjän toimittama Vihreä ostoskassi ja ostoslista.png. Alkuperäinen PNG on säilytetty muuttamattomana artwork-kansiossa, ja sen tiedostotiiviste on tarkistettu vastaamaan käyttäjän tiedostoa.
- Sama adaptive icon -resurssi on tavallisena kuvakkeena ja roundIcon-kuvakkeena. Valkoinen pohja ja suhteellinen läpinäkyvä etualamarginaali sovittavat kuvan Androidin kuvakemuotoihin. Alkuperäinen säilytetään artwork-kansiossa; tools/icons.ps1 tekee toistettavan resurssiviennin. Androidin valinnaisille teemakuvakkeille on erillinen yksivärinen ostoskassitunnus.
- Vanha vektorimuotoinen ostoskassikuvake poistettu. Versionumero säilyy 1.0:ssa ja koontinumero kasvaa neljään.
- Tarkistukset: puhdas APK-rakennus ja kaikki 11 testiä läpäisty. Lopullinen lint: 0 virhettä, 0 varoitusta. Etualakuvan vienti tarkistettu silmämääräisesti. APK:n versiotiedot ja aiempien koontien kanssa yhtenevä allekirjoitus tarkistettu. Kuvaketta ei ole tarkistettu puhelimen käynnistysvalikossa eikä APK:ta asennettu puhelimeen tässä tehtävässä.

## 1.0 (koonti 3) – 3.12.2026

- Korjattu viisi lint-varoitusta: asetukset tallennetaan apply()-kutsulla, kaksi valintaruututekstiä siirretty tekstiresursseihin ja kohde-API nostettu 37:ään.
- Lisätty Android 12+:n dataExtractionRules: kaikki tallennusalueet suljetaan pois pilvivarmuuskopioinnista ja Android-laitesiirrosta. allowBackup=false ja fullBackupContent=false kattavat myös vanhemmat Android-versiot. Sovelluksen paikallinen tallennusmalli säilyy.
- Kohde-API:n muutosta varten tarkistettu Android 17:n kohdistettujen muutosten dokumentaatio. Sovellus ei käytä verkko-, yhteystieto-, media-, widget- tai taustapalvelu-API:ja; käyttöliittymä käyttää tavallisia Android-komponentteja ja mukautuvia reunuksia. Android 17:n laitetestiä ei ole tehty.
- Ohjeet: https://developer.android.com/about/versions/17/behavior-changes-17 ja https://developer.android.com/identity/data/autobackup#xml-changes
- Tarkistukset: kaikki 11 testiä läpäisty; assembleDebug ja lintDebug onnistuvat. Lint-raportti: No issues found (0 virhettä, 0 varoitusta). APK: versionName 1.0, versionCode 3, minSdk 26, targetSdk 37; allekirjoitus vastaa aiempia koonteja. APK:ta ei asennettu puhelimeen tässä tehtävässä.

## 1.0 (koonti 2) – 3.12.2026

- Lisätty Valikko, josta avataan Asetukset ja Tietoja sovelluksesta. Valikko näyttää myös version ja koontinumeron.
- Tietosivu ottaa mallia HuoltoTaskun AboutScreen-näkymästä: sovelluksen nimi, versio, kuvaus, tekijä Mikko Nurmesniemi, palaute, teknologia- ja lisenssitiedot sekä Codex-maininta.
- Palautepainike avaa käyttäjän oman sähköpostisovelluksen osoitteeseen PalauteTasku@gmail.com. Aiheessa näkyvät sovellus, versio ja koontinumero. Ostoslistoja tai muita käyttäjätietoja ei lisätä viestiin eikä palautetta lähetetä automaattisesti. Osoitteen voi kopioida tietosivulta myös ilman sähköpostisovellusta.
- Lisenssitiedot sisältävät todellisen runtime-riippuvuusluettelon (Kotlin Standard Library 2.2.10 ja JetBrains Annotations 13.0) sekä paikallisen Apache 2.0 -lisenssitekstin. Kirjastojen lisenssit on tarkistettu paikallisen Gradle-välimuistin Maven POM -tiedoista.
- Etusivu, valikko ja tietosivu käyttävät samoja APK:sta generoituja BuildConfig-versiotietoja. Versio säilyy 1.0:ssa ja koontinumero kasvaa kahteen.
- Testattu myös valikon ja tietosivun versioiden yhtenevyys, paikallisen lisenssitekstin avautuminen, palaaminen lisenssitiedoista tietosivulle ja sähköpostin vastaanottaja sekä versiotiedot ilman ostoslistatietoja. Kaikki 11 testiä läpäisty; APK-rakennus ja lint onnistuvat. Allekirjoitus vastaa koontia 1. Laitteella tietosivua ei ole tarkistettu eikä päivitystä asennettu.

## 1.0 (koonti 1) – 3.12.2026

Ensimmäinen Android-versio:

- Nopea monirivinen ostoslistan luonti ja muokkaus, valinnainen nimi.
- Aktiiviset listat ja arkisto, käsin arkistointi ja palautus.
- Oletuksena arkistointi 12 tuntia luomisesta, asetuksissa muutettava viive.
- Vapaaehtoinen arkiston siivous säilytysiän mukaan, oletus 30 päivää ja toiminto pois käytöstä.
- Säilytä-merkintä estää automaattisen poiston.
- Jokaisessa listassa roskiskuvake ja käsipoiston vahvistus.
- SQLite-tallennus, ei verkkoyhteyttä eikä tausta-ajastinta. Vanheneminen tarkistetaan sovellukseen palatessa.
- Sovelluksessa näkyy versionumero ja koontinumero erikseen. Koontinumero kasvaa jokaisessa jaettavassa paketissa.

Testaus: seitsemän tietokantatestiä tarkistaa arkistoinnin ja poiston täsmälliset aikarajat, pitkän käyttötauon, suojauksen, muokkauksen, käsipoiston, palautuksen ja tietojen säilymisen tietokantaa uudelleen avattaessa. Kaksi Robolectric-käyttöliittymätestiä tarkistaa listan luonnin, näkymän uudelleenluonnin, tyhjän listan torjunnan ja asetusten avaamisen.

Lopullinen tarkistus: kaikki 9 testiä läpäisty; assembleDebug ja lintDebug onnistuvat. Lint: 0 virhettä, 5 varoitusta (asetusten synkroninen tallennus, target API 36, varmuuskopioinnin Android 12 -lisämääritys ja kaksi käännösresurssihuomiota). APK:n allekirjoitus ja paketin versiotiedot tarkistettu. Julkinen allekirjoitusvarmenteen SHA-256: `b3c16d4e25ccac5f492636c1d04de8445be5d16d77eb49cf669443e0c15e04f9`.

Puhelinta ei ollut USB-yhteydessä. APK:n asennus, näppäimistön ja näyttöasettelun käytännön tarkistus sekä laitteen uudelleenkäynnistyksen jälkeinen käyttö ovat vielä tekemättä. Käyttöliittymätestit käyttävät Android 13 -ympäristöä; muita Android-versioita ei ole laitetestattu.

APK on kehitysavaimella allekirjoitettu debug-paketti. Pysyvä paikallinen avain säilytetään lähdepuun ulkopuolella. Alkuperäinen kehitysrepo on yksityinen; julkinen lähdetilannekuva ja APK-jakelu ovat Tenuke/OstosTasku-apk-repositoriossa.

## Julkinen jakelu – 3.12.2026

- Luotu Tenuke/OstosTasku-apk KuvaTasku-apk:n mallin mukaisesti: APK ja tarkistussumma, MIT-lisensoitu lähdetilannekuva, asennusohje, kehittäjäohje ja varmennusraportti.
- Julkaisu 1.0 (koonti 4) käyttää aiemmin julkaistua APK:ta muuttamattomana; koontinumeroa ei kasvatettu eikä vanhoja julkaisuja korvattu.
- Julkisessa lähteessä koontipolut voi määrittää Gradle-ominaisuuksilla ja testien väliaikaishakemisto luodaan tarvittaessa. Sovelluksen Java-lähteet ja resurssit säilyvät ennallaan. Avaimia tai yksityistä Git-historiaa ei julkaista.
- Alkuperäisen lähteen 11 testin ja lintin tulokset tarkistettu. APK:n SHA-256 vastaa aiempaa julkaisua. Puhelinasennusta, päivityksen tietojen säilymistä tai kuvaketta laitteella ei tarkistettu.

