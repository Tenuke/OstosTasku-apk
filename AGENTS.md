# OstosTasku

- Suomenkielinen, yksinkertainen paikallinen Android-ostoslistasovellus.
- Lue README.md ennen toiminnallisia muutoksia. Tietojen säilyminen päivityksessä on tärkeää.
- Säilytä-merkintä estää vain automaattisen poiston; käsipoisto vahvistetaan käyttäjältä.
- Ei taustalla toimivaa ajastinta. Arkistointi ja siivous tarkistetaan sovellukseen palatessa.
- Pidä työkalut, avaimet, välimuistit ja rakennustulokset lähdepuun ulkopuolella: D:/DevTools/OstosTasku ja D:/Build/OstosTasku.
- Rakentaminen: tools/gradle.ps1. Älä muuta muiden Tasku-sovellusten lähteitä, avaimia tai välimuisteja.
- Aja tietokannan aikarajatestit ja Android lint ennen APK:n luovutusta. Raportoi erikseen laitteella tekemättä jääneet tarkistukset.
- Ylläpidä erillistä versionumeroa ja koontinumeroa. Näyttömuoto: 1.0 (koonti 1). versionName on ominaisuusversio; versionCode on jokaisessa uudessa jaettavassa APK:ssa kasvava koontinumero. Seuraava saman ominaisuusversion koonti on 1.0 (koonti 2). Päivitä README ja KEHITYS.md sekä käytä molempia numeroita APK:n nimessä ja GitHub-julkaisussa. Älä korvaa vanhaa julkaisua eri sisällöllä.
- Etusivu, Valikko ja Tietoja sovelluksesta näyttävät samat BuildConfig-versiotiedot. Kun runtime-riippuvuudet muuttuvat, päivitä assets/third-party-notices.txt ja tarkista lisenssinäkymä; älä listaa pelkkiä testiriippuvuuksia APK:n kirjastoina.
