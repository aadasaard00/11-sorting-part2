# Soveltava tehtävä: "Sukunimien lajittelu"

Kuusi sukunimeä ovat alussa sekaisin. Valintalajittelu ja lisäyslajittelu vievät ne suomen aakkosjärjestykseen. Kumpikin tapa vertaa nimiä eri kohdasta ja siirtää niitä eri hetkellä. Alla olevat kuvat toistavat saman animaation: keltaisella merkitty nimi on juuri nyt käsittelyssä, vihreä nimi on jo lopullisella paikallaan tai kuuluu valmiiseen alkuosaan.

Esimerkkinimet ovat **Järvinen, Virtanen, Juslin, Aaltonen, Pekkarinen, Tenkanen**. Järjestyksessä ne ovat **Aaltonen, Juslin, Järvinen, Pekkarinen, Tenkanen, Virtanen**. Animaatiossa paikat numeroidaan ykkösestä. Taulukossa indeksit alkavat nollasta, joten animaation paikka 1 on indeksi 0 ja paikka 4 on indeksi 3.

## Tehtävän aloittaminen

Forkkaa ensin tämä repositorio omaan GitHub-repositorioosi GitHubin **Fork**-painikkeella ja kloonaa vasta sitten oma forkkisi koneellesi:

```sh
git clone https://github.com/<oma-github-tunnuksesi>/11-sorting-part2.git
```

Avaa kloonattu projekti koodieditorissasi. Tarvitset Javan version 21. Pääohjelman saat ajoon koodieditorissasi tai komennolla `./gradlew run` (Windowsissa `.\gradlew.bat run`). Aja komento projektin juuresta, samasta kansiosta jossa `names-1000.txt` on.

## Testaaminen

Tehtävän osille on valmiit [JUnit](https://junit.org/)-yksikkötestit hakemistossa [src/test/java](./src/test/java/). Kunkin osan kohdalla kerrotaan, millä testiluokalla se arvioidaan. Voit ajaa testit koodieditorisi testaustyökalulla ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) tai [Gradlella](https://docs.gradle.org/current/userguide/java_testing.html), esimerkiksi:

```
./gradlew test --tests SelectionSortTest       # unix
.\gradlew.bat test --tests SelectionSortTest   # windows
```

Lisää komennon loppuun `--info`, jos haluat tarkemmat tiedot epäonnistuneista testeistä. Testien tekniseen toteutukseen ei tarvitse perehtyä. Saat kirjoittaa omia testejä lisää, mutta älä muuta tai poista valmiita testejä.

Älä muuta valmiiden luokkien, metodien ja konstruktorien nimiä, parametreja tai paluuarvojen tyyppejä, sillä silloin testit eivät käänny. Saat tiedoston alkuperäisen version takaisin komennolla `git restore <tiedoston polku>` tai kurssijärjestelmän **Palauta lähtökoodi** -toiminnolla.

Jokainen toteutettava metodi testataan erikseen. `swap` vaihtaa kaksi nimeä eikä kadota muita. `findMinIndex` palauttaa saman nimen, joka on ensimmäisenä, kun jakso järjestetään komennolla `Arrays.sort(kopio, NameSorter.ORDER)`. `insertionStep` jättää alkuosan samaan järjestykseen kuin `Arrays.sort` ja jättää loppupään paikalleen. `selectionSort` ja `insertionSort` järjestävät koko taulukon, ja tulos verrataan samaan `Arrays.sort`-kutsuun. Vertailu tehdään esimerkin kuudelle nimelle, tiedoston `names-1000.txt` nimille sekä muille taulukoille, joissa on muun muassa Å-, Ä- ja Ö-alkuisia nimiä.

## Palauttaminen ja pisteet

Jokaisella tehtävän osalla on kurssijärjestelmässä (https://jtjuslin.kapsi.fi/java) oma sivunsa, jonka koodikentissä on osan koodipohja. Kopioi ratkaisusi koodikenttiin tai kirjoita se suoraan niihin. **Testaa ilman palautusta** ajaa osan testit tallentamatta pisteitä, ja **Lähetä** palauttaa ratkaisun. Jokainen testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi, ja pisteet jaetaan hyväksyttyjen testiluokkien mukaan.

**Pisteet kahdessa vaiheessa**

1. Kun ratkaisusi menee läpi kurssijärjestelmässä, saat osasta **puolet pisteistä**.
2. Pushaa lopuksi kaikki julkiseen GitHub-repositorioosi. Paina tämän jälkeen osan sivulla **Lähetä tarkistettavaksi** -nappia. Kun testit menevät läpi, saat osasta **täydet pisteet**. Repositorio saa jäädä julkiseksi.

GitHubissa ei ole arvioivaa YAML-tehtävävirtaa (GitHub Actions -workflowta), eikä `git push` käynnistä arviointia. Kun painat **Lähetä tarkistettavaksi**, kurssijärjestelmän botti hakee koodisi repositoriostasi ja tarkistaa sen samoilla testeillä. Molemmat vaiheet pitää tehdä ennen luvun määräaikaa. Voit lähettää ratkaisusi niin monta kertaa kuin tarvitset, ja voimaan jää paras tulos.


## Esimerkki ja nimilista

Pieni demo tulostaa kuusi sukunimeä tähän päätteeseen, ensin valintalajittelun askeleet ja sitten lisäyslajittelun askeleet. Kumpikin lista tulostetaan myös valmiilla metodilla `selectionSort` tai `insertionSort`. Nimet ennen lajittelua:

```
Järvinen, Virtanen, Juslin, Aaltonen, Pekkarinen, Tenkanen
```

Suomen aakkosjärjestyksessä:

```
Aaltonen, Juslin, Järvinen, Pekkarinen, Tenkanen, Virtanen
```

Tiedosto [names-1000.txt](./names-1000.txt) on sekoitettu 30 nimen ote 1 000 nimen harjoituslistasta. Yksi rivi on yksi nimi muodossa `Sukunimi, Etunimi`. Älä muokkaa tiedostoa käsin. Ohjelma kirjoittaa siihen lajittelun välivaiheet ja palauttaa lopuksi sekoitetun järjestyksen. Jos keskeytät ajon kesken, palauta tiedosto komennolla `git restore names-1000.txt`.

Järjestys on suomen aakkosjärjestys: A…Z ja sen jälkeen Å, Ä, Ö. Käytä vertailuun metodia `NameSorter.compare`. Testien vertailukohta on `Arrays.sort(kopio, NameSorter.ORDER)`, ja `ORDER` kutsuu samaa `compare`-metodia. Älä käytä `String.compareTo`-metodia. Javan oletusjärjestys laittaa Ä-kirjaimen ennen Å-kirjainta, mutta suomen aakkosissa Å tulee ennen Ä:tä ja Ä ennen Ö:tä. Esimerkissä `Juslin` tulee ennen nimeä `Järvinen`, koska u tulee ennen ä:tä. Tämä pitää paikkansa molemmissa järjestyksissä, mutta Å ja Ä eivät.

## Nimien seuraaminen päätteessä

Aja ohjelma yhdessä ikkunassa ja seuraa tiedostoa toisessa. Molemmat komennot käynnistetään projektin juuresta. Ohjelma kirjoittaa taulukon tiedostoon jokaisen valintakierroksen ja jokaisen lisäysaskeleen jälkeen ja odottaa `Main.STEP_PAUSE_MILLIS` millisekuntia (oletus 500). Puolen sekunnin välein katsova komento ehtii siis näyttää muutoksen. Koko ajo kestää noin puoli minuuttia. Saat nopeuttaa tai hidastaa demoa muuttamalla vakiota.

```sh
watch -d -n 0.5 'head -n 30 names-1000.txt'
```

Komento näyttää koko lajittelun ilman, että tiedostoa tarvitsee vierittää. Nimiä on 30, ja `head` tulostaa niistä 30 ensimmäistä eli kaikki.

* `watch` ajaa heittomerkeissä olevan komennon yhä uudelleen. Heittomerkit tarvitaan, jotta pääte ei suorita `head`-komentoa vain kerran.
* `-d` korostaa rivit, jotka muuttuivat edelliseen kertaan verrattuna. Siirtynyt nimi erottuu listasta.
* `-n 0.5` on tauko kierrosten välissä sekunteina. `0.5` on puoli sekuntia.
* `head -n 30` tulostaa tiedoston 30 ensimmäistä riviä ja jättää loput näyttämättä. Tässä tiedostossa rivejä on 30, joten näet koko listan.

`watch` tulostaa oman otsikkorivin ja tyhjän rivin komentojen yläpuolelle. Vedä pääteikkuna niin korkeaksi, että otsikko ja 30 nimeä näkyvät yhtä aikaa (noin 34 riviä). Silloin ikkunaa ei tarvitse vierittää.

Git Bashissa `watch` ei ole valmiina. Jos komento puuttuu, käytä silmukkaa. `clear` tyhjentää ikkunan, `head` tulostaa nimet ja `sleep` odottaa puoli sekuntia. Lopeta silmukka näppäimillä Ctrl+C.

```sh
while true; do clear; head -n 30 names-1000.txt; sleep 0.5; done
```

Macin Terminalissa voit asentaa saman `watch`-komennon Homebrewlla ja käyttää sitten ensimmäistä komentoa:

```sh
brew install watch
```

Sama `while`-silmukka toimii Macissakin, jos et halua asentaa `watch`-komentoa.

Kun ohjelma on käynnissä, valintalajittelu kirjoittaa tiedoston ensin ja lisäyslajittelu sen jälkeen, jälleen sekoitetuista nimistä. Konsoliin tulostuu, montako kierrosta on mennyt. Lopuksi ohjelma kirjoittaa tiedostoon alkuperäisen sekoitetun järjestyksen, jotta `git status` ei jää näyttämään muutosta.


## Osa 1: valintalajittelu *(soveltava, 50 %)*

**Käsiteltävä jakso** alkaa heti niiden nimien jälkeen, jotka on jo asetettu lopullisille paikoilleen, ja jatkuu listan loppuun. Jokaisella kierroksella jakso lyhenee yhdellä nimellä.

1. **Ensimmäinen kierros, paikat 1–6.** Mukana ovat kaikki kuusi nimeä. Etsi aakkosissa ensimmäinen nimi. Se on Aaltonen paikalla 4 (indeksi 3). Vaihda Aaltonen ja Järvinen keskenään. Aaltonen on nyt lopullisella paikallaan.
2. **Toinen kierros, paikat 2–6.** Tutki enää nimiä Virtanen, Juslin, Järvinen, Pekkarinen ja Tenkanen. Näistä ensimmäinen on Juslin. Vaihda Juslin ja Virtanen keskenään. Seuraava kierros alkaa paikasta 3.

**Miten tämä eroaa kuplalajittelusta?** Valintalajittelu muistaa etsinnän aikana pienimmän löytämänsä nimen ja tekee kierroksen lopussa enintään yhden vaihdon. Aaltonen siirtyy siis suoraan paikalta 4 paikalle 1. Kuplalajittelu vertaa vierekkäisiä nimiä ja vaihtaa väärässä järjestyksessä olevan parin heti. Siinä Aaltonen pääsee ensimmäiseksi kolmen naapurivaihdon kautta.

![Valintalajittelu. Aaltonen siirtyy ensimmäiseksi, sen jälkeen Juslin, Järvinen, Pekkarinen ja Tenkanen. Keltainen nimi on vertailussa, vihreä on jo paikallaan.](./images/valintalajittelu.gif)

Toteuta [NameSorter](./src/main/java/sorting/NameSorter.java)-luokkaan nämä metodit. Jätä nimet, parametrit ja paluutyypit ennalleen.

* `swap(String[] names, int i, int j)` vaihtaa kahden indeksin nimet keskenään. Jos pienin on jo jakson ensimmäisenä, vaihda indeksi itsensä kanssa: taulukko ei muutu.
* `findMinIndex(String[] names, int from)` palauttaa pienimmän nimen indeksin väliltä `from` … taulukon loppuun. Indeksejä ennen `from` ei katsota. Jos pienimpiä on useita, palauta niistä ensimmäinen. Vertaa nimiä `compare`-metodilla.
* `selectionSort(String[] names)` järjestää koko taulukon. Toista jakson alkua `start` nollasta lähtien: etsi pienin metodilla `findMinIndex(names, start)` ja vaihda se paikalle `start` metodilla `swap`. Kirjoita tulos samaan taulukkoon.

Arvioinnissa ajetaan testiluokka [SelectionSortTest](./src/test/java/sorting/SelectionSortTest.java). Testit tarkistavat vaihdon, pienimmän indeksin ja valmiin järjestyksen. Järjestys verrataan kutsun `Arrays.sort(kopio, NameSorter.ORDER)` tulokseen.


## Osa 2: lisäyslajittelu *(soveltava, 50 %)*

**Mitä lisäyslajittelu muistaa?** Kierroksen alussa kaikki ennen seuraavaa käsiteltävää nimeä olevat nimet ovat keskenään aakkosjärjestyksessä. Ne ovat tallessa samassa taulukossa. Myöhemmin vastaan tuleva nimi voi vielä mennä niiden edelle.

* `i` kertoo, mistä kohdasta seuraava nimi poimitaan. Tätä kohtaa edeltävä osa on kierroksen alussa järjestyksessä. Silmukka alkaa indeksistä 1, koska yhden nimen alkuosa on jo järjestyksessä.
* `key` pitää poimitun nimen tallessa koko kierroksen ajan. Animaatiossa tämä nimi näkyy sivussa.
* Vapaa paikka kertoo, mihin poimittu nimi voidaan kirjoittaa. Vertaa poimittua nimeä vapaata paikkaa edeltävään nimeen. Jos edeltävä nimi tulee aakkosissa myöhemmin, siirrä se yhden paikan oikealle. Vapaa paikka siirtyy samalla vasemmalle.

Animaatiossa aukko näkyy tyhjänä rivinä. Javassa aukkoa ei tallenneta `null`-arvona. Pidä poimittu nimi muuttujassa ja kopioi suuremmat nimet yhden indeksin oikealle. Kun `insertionStep` palaa, taulukossa ei ole tyhjää paikkaa.

**Esimerkki.** Kun poimit Juslinin kolmannelta riviltä (indeksi 2), alkuosassa ovat järjestyksessä Järvinen ja Virtanen. Pidä Juslin sivussa. Siirrä ensin Virtanen riviltä 2 riville 3 ja sitten Järvinen riviltä 1 riville 2. Nyt ensimmäinen rivi on vapaa, joten aseta Juslin siihen. Alkuosa on nyt **Juslin, Järvinen, Virtanen**. Seuraavalla kierroksella Aaltonen pääsee vielä niiden kaikkien edelle.

Etsintä päättyy, kun saavut taulukon alkuun tai kun vapaata paikkaa edeltävä nimi on aakkosissa ennen poimittua nimeä tai sama kuin se. Koska alkuosa on jo järjestetty, kaikki sitä ylemmätkin nimet voivat jäädä paikoilleen. Kohdan `i` jälkeisiä nimiä ei siirretä.

![Lisäyslajittelu. Poimittu nimi odottaa sivussa, ja sitä myöhemmät nimet siirtyvät alaspäin. Alkuosa kasvaa: Juslin, Järvinen, Virtanen, ja seuraavalla kierroksella Aaltonen niiden eteen.](./images/lisayslajittelu.gif)

Toteuta samaan luokkaan:

* `insertionStep(String[] names, int index)` liittää kohdassa `index` olevan nimen järjestettyyn alkuosaan `names[0 .. index - 1]`. Alkuosa on kutsuttaessa jo järjestyksessä. Hännän `names[index + 1 ..]` pitää säilyä ennallaan.
* `insertionSort(String[] names)` järjestää koko taulukon. Käy indeksit `1` … loppuun ja kutsu jokaiselle `insertionStep`. Kirjoita tulos samaan taulukkoon.

Arvioinnissa ajetaan testiluokka [InsertionSortTest](./src/test/java/sorting/InsertionSortTest.java). Testit tarkistavat yksittäisen lisäysaskeleen alkuosan ja hännän sekä koko taulukon järjestyksen. Tulos verrataan kutsun `Arrays.sort(kopio, NameSorter.ORDER)` tulokseen.

Metodeja `compare`, `exampleNames`, `readNames` ja `writeNames` ei tarvitse toteuttaa. Pääohjelma [Main](./src/main/java/sorting/Main.java) on valmis demo: se kutsuu apumetodeja askel kerrallaan, jotta konsoli ja `names-1000.txt` näyttävät välivaiheet. Testit kutsuvat suoraan `selectionSort`- ja `insertionSort`-metodeja, joten pelkkä pääohjelman silmukka ei riitä ratkaisuksi.


## Lisenssi ja tekijät

Tämän tehtävän on laatinut Jukka Juslin kurssin aiempien tehtävärepositorioiden rakenteen pohjalta, ja se on lisensoitu [Creative Commons BY-NC-SA -lisenssillä](https://creativecommons.org/licenses/by-nc-sa/4.0/). Nimilista on harjoitusaineistoa: 1 000 keksittyä nimeä, joista tiedostoon on otettu 30 nimen sekoitettu ote.
