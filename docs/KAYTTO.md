# OstosTasku

Yksinkertainen suomenkielinen Android-ostoslistasovellus. Tiedot tallennetaan puhelimen omaan SQLite-tietokantaan. Sovellus ei tarvitse verkkoyhteyttä, käyttäjätiliä tai taustapalvelua.

## Käyttö

- Valitse **Uusi ostoslista**. Kirjoita ostokset omille riveilleen ja tallenna. Nimi on valinnainen.
- **Muokkaa** avaa listan uudelleen. Tallentamattomat muutokset peruutetaan Peruuta-painikkeella.
- Lista siirtyy arkistoon oletuksena 12 tunnin kuluttua luomisesta. Tarkistus tehdään sovelluksen käynnistyessä ja siihen palattaessa sekä asetuksia tallennettaessa. Taustalla ei ajeta ajastinta.
- Asetuksissa arkistointiviiveen voi valita kokonaisina tunteina (1–87600).
- Automaattinen poisto on oletuksena pois käytöstä. Sen voi ottaa käyttöön ja valita arkistossa säilytysajan päivinä (1–36500, oletus 30). Poiston tarve tarkistetaan sovellukseen palatessa; erillistä siivousajastinta ei tarvita.
- **Säilytä** estää automaattisen poiston. Lista voi silti arkistoitua.
- Jokaisessa listassa on roskiskuvake. Käsipoisto pyytää vahvistuksen ja poistaa listan pysyvästi myös silloin, kun Säilytä on valittuna.
- Arkistosta **Palauta** tuo listan aktiiviseksi ja aloittaa arkistointiajan alusta. Muokkaaminen ei muuten muuta luontiaikaa.
- **Valikko** avaa asetukset ja **Tietoja sovelluksesta** -näkymän. Versio ja koontinumero näkyvät etusivulla, valikossa ja tietosivulla. Tietosivulla ovat myös tekijä, palaute sekä teknologia- ja lisenssitiedot.
- Tietosivun palautepainike avaa sähköpostisovelluksen osoitteeseen **PalauteTasku@gmail.com**. Viestin aiheeseen lisätään sovelluksen versio ja koonti; ostoslistoja ei liitetä viestiin. Lähettäminen tehdään itse sähköpostisovelluksessa.

Arkistoinnin aikaleima lasketaan automaattisessa arkistoinnissa luontiajasta ja arkistointiviiveestä. Pitkän käyttötauon jälkeen suojaamaton lista voidaan siten sekä arkistoida että poistaa samalla tarkistuksella. Käsin arkistoitu lista saa arkistointiajaksi käsin arkistoinnin ajan. Asetusten lyhentäminen voi siivota vanhoja listoja heti.

Tiedot säilyvät sovellusta päivitettäessä, kun pakettitunnus ja allekirjoitus säilyvät samoina. Sovelluksen poistaminen tai sen tietojen tyhjentäminen hävittää listat. Varmuuskopiointia ei ole tässä versiossa.

## Rakentaminen Windowsissa

```powershell
./tools/gradle.ps1 :app:testDebugUnitTest :app:assembleDebug :app:lintDebug --offline
```

Työkalujen polut ovat `tools/paths.json`-tiedostossa. Työkalut, välimuistit, allekirjoitusavain ja rakennustulokset sijaitsevat lähdekansion ulkopuolella. APK syntyy polkuun `D:/Build/OstosTasku/current/app/outputs/apk/debug/app-debug.apk`. Säilytä `D:/DevTools/OstosTasku/development.keystore`, jotta seuraavat kehitysversiot voidaan asentaa päivityksinä.

Pakettitunnus: `fi.ostostasku`. Versio: 1.0 (koonti 4). Android 8 tai uudempi. Kohde-API 37.

Sovelluskuvake käyttää käyttäjän toimittamaa vihreän ostoskassin kuvaa. Muuttamaton alkuperäinen on `artwork/launcher-original.png`. `tools/icons.ps1` vie siitä Android-resurssin, jossa on läpinäkyvä turvamarginaali. Androidin adaptive icon sovittaa kuvan laitteen kuvakemuotoon; valinnaisille teemakuvakkeille on yksivärinen ostoskassitunnus.

Versionumero (versionName) ja koontinumero (versionCode) pidetään erillisinä. Koontinumero kasvaa jokaisessa uudessa jaettavassa APK:ssa; versionumero kasvaa ominaisuusversioiden mukana. Seuraava saman ominaisuusversion koonti on 1.0 (koonti 5). Julkaistujen pakettien sisältöä ei vaihdeta samalla koontinumerolla.
