# OstosTasku – Android-sovellus ja lähdekoodi

[Lataa uusin APK](https://github.com/Tenuke/OstosTasku-apk/releases/latest).
Nykyinen versio: **1.0 (koonti 4)**. [Lataa suoraan](https://github.com/Tenuke/OstosTasku-apk/releases/download/v1.0-4/OstosTasku-1.0-koonti-4-debug.apk).
Android 8 tai uudempi.

Suomenkielinen paikallinen ostoslista. Luo ja muokkaa listoja, arkistoi ja palauta niitä. Arkistointi tapahtuu oletuksena 12 tunnin kuluttua. Automaattinen poisto on valinnainen ja oletuksena pois käytöstä. Säilytä estää automaattisen poiston; käsipoisto vahvistetaan aina. Tarkistukset tehdään sovellukseen palatessa, ilman tausta-ajastinta.

Sovellus ei tarvitse verkkoyhteyttä tai käyttäjätiliä. Listat tallennetaan puhelimeen. Varmuuskopiointia ei ole; sovelluksen poistaminen tai tietojen tyhjentäminen hävittää listat.

## Asennus puhelimeen

1. Lataa APK ja avaa se puhelimen latauksista.
2. Salli tarvittaessa APK:n avaavalle selaimelle tai tiedostosovellukselle asennus tästä lähteestä.
3. Valitse Asenna. Asenna aiemman OstosTaskun päivityksenä, jotta tiedot säilyvät. Älä poista aiempaa sovellusta.
4. Voit poistaa asennusluvan jälkeenpäin Androidin asetuksista.

Päivitys edellyttää samaa pakettitunnusta ja allekirjoitusta. Julkaisu on pysyvällä kehitysavaimella allekirjoitettu **debug-APK**. Google Play -kelpoisuutta ei ole varmennettu.
Julkaisun SHA256SUMS.txt sisältää tarkistussumman. APK ei sisällä käyttäjän ostoslistoja.

## Lähdekoodi ja ohjeet

Oma lähdekoodi ja dokumentaatio julkaistaan [MIT-lisenssillä](LICENSE) KuvaTasku-apk:n mallin mukaisesti. Riippuvuuksien lisenssit ovat [erikseen](THIRD_PARTY_NOTICES.md).

- [Käyttöohje ja alkuperäiset koontitiedot](docs/KAYTTO.md)
- [Kehittäjän ohje](docs/KEHITTAJALLE.md)
- [Testaus ja varmennus](docs/VARMENNUS.md)
- [Kehitysloki](KEHITYS.md)
- [Muutosten tekeminen](CONTRIBUTING.md)

Julkinen repositorio on erillinen lähdetilannekuva. Yksityisen kehitysrepositorion historiaa, allekirjoitusavaimia, välimuisteja tai käyttäjätietoja ei jaeta. Synkronointi ei ole automaattinen.
Palaute: PalauteTasku@gmail.com.
