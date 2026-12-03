# Varmennus 3.12.2026

Versio 1.0 (koonti 4), pakettitunnus fi.ostostasku, Android 8+, kohde-API 37.
Alkuperäinen lähdecommit: 3913282e0927bd10553e96f4e085676039866a44.

Julkaistava APK on sama kuin aiemmin jaettu koonti 4. SHA-256:
72d49fde21f9fc7af7e34c5e568fa4c04b931ae493f046e504c75b90441b1398

Ennen julkista jakelua suoritettiin :app:testDebugUnitTest ja :app:lintDebug --offline alkuperäisessä kehityspuussa. Gradle hyväksyi aiemmat tulokset ajantasaisina: 7 tietokantatestiä ja 4 käyttöliittymätestiä, ei epäonnistumisia. Lint: No issues found (0 virhettä, 0 varoitusta).

Tietokantatestit kattavat aikarajat, pitkän käyttötauon, Säilytä-suojauksen, muokkauksen, käsipoiston, palautuksen ja tietokannan uudelleenavauksen. Käyttöliittymätestit käyttävät Robolectricia.

## Laitteella tekemättä

Koontia 4 ei ole tässä tehtävässä asennettu puhelimeen. Päivityksen tietojen säilyminen, käynnistysvalikon kuvake, näppäimistö, näyttöasettelu ja laitteen uudelleenkäynnistyksen jälkeinen käyttö odottavat laitetarkistusta. Android 17:n laitetestiä ei ole tehty.

Julkinen lähde ei takaa bittitarkasti samanlaista APK:ta: alkuperäinen allekirjoitusavain ei kuulu jakeluun.

Julkisen lähteen erillisessä koontipuussa assembleDebug onnistui. Koontipolkujen siirrettävyys tarkistettiin omalla buildRoot-arvolla. Sovelluksen app/src-tiedostojen Git-sisällöt vastaavat alkuperäistä. Testien käyttämä java.io.tmpdir luodaan ennen testejä.

Erillisen julkisen lähteen lopullinen testiajo läpäisi kaikki 11 testiä (7 tietokantatestiä ja 4 käyttöliittymätestiä). Myös lintDebug valmistui: No issues found. Ensimmäinen yritys pysähtyi puuttuvaan testien väliaikaishakemistoon; julkinen koontimääritys korjattiin luomaan hakemisto. Robolectricin Android-testiriippuvuus kopioitiin alkuperäisestä paikallisesta välimuistista erilliseen testivälimuistiin.
