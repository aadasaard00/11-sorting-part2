package sorting;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Näyttää valintalajittelun ja lisäyslajittelun kuudella esimerkinimellä ja
 * kirjoittaa tiedoston {@code names-1000.txt} välivaiheet näkyviin.
 *
 * <p>
 * Esimerkki tulostuu tähän päätteeseen. Pidemmän listan askeleet kirjoitetaan
 * projektin juuressa olevaan tiedostoon, jotta niitä voi seurata toisessa
 * ikkunassa komennolla {@code watch -d -n 0.5 'head -n 30 names-1000.txt'}.
 * Askel käyttää metodeja {@link NameSorter#findMinIndex}, {@link NameSorter#swap}
 * ja {@link NameSorter#insertionStep}. Metodit {@link NameSorter#selectionSort}
 * ja {@link NameSorter#insertionSort} ajetaan samoille nimille vielä kokonaisina.
 */
public class Main {

    /**
     * Tauko tiedostoon kirjoitettavien askelten välissä, millisekunteina.
     * Puolen sekunnin välein katsova {@code watch} ehtii näyttää muutoksen.
     */
    public static final long STEP_PAUSE_MILLIS = 500;

    /**
     * Ajaa molemmat demot. Tiedosto {@code names-1000.txt} luetaan projektin
     * juuresta ja palautetaan lopuksi sekoitettuun alkutilaan.
     *
     * @param args ei käytössä
     * @throws IOException          jos nimilistaa ei voi lukea tai kirjoittaa
     * @throws InterruptedException jos tauko keskeytetään
     */
    public static void main(String[] args) throws IOException, InterruptedException {
        demonstrateExample();
        traceNameFile(Path.of("names-1000.txt"));
    }

    /**
     * Tulostaa kuuden sukunimen valintalajittelun ja lisäyslajittelun.
     */
    static void demonstrateExample() {
        String[] selectionSteps = NameSorter.exampleNames();
        System.out.println("Esimerkki ennen lajittelua:");
        System.out.println(format(selectionSteps));
        System.out.println();

        System.out.println("Valintalajittelu askelittain:");
        System.out.println(format(selectionSteps));
        for (int start = 0; start < selectionSteps.length - 1; start++) {
            int min = NameSorter.findMinIndex(selectionSteps, start);
            NameSorter.swap(selectionSteps, start, min);
            System.out.println(format(selectionSteps));
        }

        String[] selected = NameSorter.exampleNames();
        NameSorter.selectionSort(selected);
        System.out.println("selectionSort: " + format(selected));
        System.out.println();

        String[] insertionSteps = NameSorter.exampleNames();
        System.out.println("Lisäyslajittelu askelittain:");
        System.out.println(format(insertionSteps));
        for (int index = 1; index < insertionSteps.length; index++) {
            NameSorter.insertionStep(insertionSteps, index);
            System.out.println(format(insertionSteps));
        }

        String[] inserted = NameSorter.exampleNames();
        NameSorter.insertionSort(inserted);
        System.out.println("insertionSort: " + format(inserted));
        System.out.println();
    }

    /**
     * Kirjoittaa nimilistan välivaiheet tiedostoon ja palauttaa sitten
     * alkuperäisen järjestyksen.
     *
     * @param file seurattava tiedosto
     * @throws IOException          jos tiedostoa ei voi lukea tai kirjoittaa
     * @throws InterruptedException jos tauko keskeytetään
     */
    static void traceNameFile(Path file) throws IOException, InterruptedException {
        if (!Files.exists(file)) {
            System.out.println("Tiedostoa ei löydy: " + file.toAbsolutePath());
            System.out.println("Aja ohjelma projektin juuresta, samasta kansiosta jossa names-1000.txt on.");
            return;
        }

        String[] original = NameSorter.readNames(file);
        System.out.println("Seuraa tiedostoa toisessa ikkunassa projektin juuresta:");
        System.out.println("  watch -d -n 0.5 'head -n 30 names-1000.txt'");
        System.out.println("Nimiä on " + original.length + ". Askelten väli on " + STEP_PAUSE_MILLIS + " ms.");
        System.out.println();

        try {
            String[] names = original.clone();
            System.out.println("Valintalajittelu kirjoittaa tiedostoon " + file + ".");
            NameSorter.writeNames(file, names);
            pause();
            for (int start = 0; start < names.length - 1; start++) {
                int min = NameSorter.findMinIndex(names, start);
                NameSorter.swap(names, start, min);
                NameSorter.writeNames(file, names);
                System.out.println("Valinta, kierros " + (start + 1) + "/" + (names.length - 1));
                pause();
            }

            names = original.clone();
            System.out.println("Lisäyslajittelu alkaa samoista sekoitetuista nimistä.");
            NameSorter.writeNames(file, names);
            pause();
            for (int index = 1; index < names.length; index++) {
                NameSorter.insertionStep(names, index);
                NameSorter.writeNames(file, names);
                System.out.println("Lisäys, askel " + index + "/" + (names.length - 1));
                pause();
            }
            Thread.sleep(STEP_PAUSE_MILLIS * 2);
        } finally {
            NameSorter.writeNames(file, original);
            System.out.println("Tiedosto palautettiin sekoitettuun alkujärjestykseen.");
        }
    }

    private static void pause() throws InterruptedException {
        Thread.sleep(STEP_PAUSE_MILLIS);
    }

    private static String format(String[] names) {
        return String.join(", ", names);
    }
}
