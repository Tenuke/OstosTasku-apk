# Kehittäjälle

Lähde vastaa sovellusta 1.0 (koonti 4). Käyttöliittymä on MainActivity.java-tiedostossa ja SQLite-tallennus Store.java-tiedostossa. Testit ovat app/src/test-kansiossa.

Windows: asenna JDK 17, Gradle 9.7.0 sekä Android SDK (platform 37.1 ja build-tools 37.0.0) lähdepuun ulkopuolelle. Android Gradle Plugin on 9.5.3. Ensimmäinen riippuvuuksien lataus tarvitsee verkkoyhteyden.

Muokkaa tools/paths.json oman koneen polkuihin. toolsRoot sisältää jdk/jdk-17.0.20.1+1-, gradle-9.7.0- ja android-sdk-kansiot. ownToolsRoot sisältää oman development.keystore-avaimesi. buildRoot sisältää kaikki tulokset ja välimuistit. Koontiajuri käyttää näitä polkuja; sovita JDK:n kansioversio tarvittaessa tools/gradle.ps1-tiedostossa.

Luo oma debug-avain JDK:n keytool-ohjelmalla, alias androiddebugkey, storepass ja keypass android. Älä julkaise avainta. Alkuperäistä avainta ei toimiteta. Oma allekirjoitus ei voi päivittää alkuperäistä APK:ta. Käytä omassa forkissa eri applicationId:tä, jotta alkuperäisiä listoja ei tarvitse poistaa.

    ./tools/gradle.ps1 :app:testDebugUnitTest :app:assembleDebug :app:lintDebug

APK: buildRoot/current/app/outputs/apk/debug/app-debug.apk. Myöhemmin voit käyttää --offline-valitsinta, kun riippuvuudet ovat välimuistissa. gradle-wrapperia ei toimiteta; käytä yllä määritettyä Gradlea.

Säilytä pakettitunnus, tietokannan rakenne ja allekirjoitus omien päivitystesi välillä. Testaa tietojen säilyminen päivityksessä. VersionName on ominaisuusversio ja versionCode kasvaa jokaisessa uudessa jaettavassa APK:ssa. Älä korvaa vanhaa julkaisua eri sisällöllä.

Julkisessa lähteessä on muutettu vain koontipolkujen määritys siirrettäväksi ja lisätty jakeludokumentaatio. Sovelluksen Java-lähteet, resurssit ja riippuvuudet ovat alkuperäiset.
