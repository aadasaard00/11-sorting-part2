package sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 1: vaihto, pienimmän indeksin etsintä ja valintalajittelu.
 * Testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi.
 */
@Timeout(10)
public class SelectionSortTest {

    @Test
    void exampleNamesStayInTheStartingOrder() {
        assertArrayEquals(new String[] {
            "Järvinen", "Virtanen", "Juslin", "Aaltonen", "Pekkarinen", "Tenkanen"
        }, NameSorter.exampleNames());

        String[] first = NameSorter.exampleNames();
        String[] second = NameSorter.exampleNames();
        assertNotSame(first, second);
        first[0] = "Muutettu";
        assertEquals("Järvinen", NameSorter.exampleNames()[0]);
    }

    @Test
    void swapExchangesTwoNames() {
        String[] names = NameSorter.exampleNames();
        NameSorter.swap(names, 0, 3);

        assertArrayEquals(new String[] {
            "Aaltonen", "Virtanen", "Juslin", "Järvinen", "Pekkarinen", "Tenkanen"
        }, names);
        assertArrayEquals(sorted(NameSorter.exampleNames()), sorted(names),
                "vaihto ei saa hävittää nimiä");
    }

    @Test
    void swapWithItselfKeepsTheOrder() {
        String[] names = NameSorter.exampleNames();
        String[] before = names.clone();
        NameSorter.swap(names, 2, 2);
        assertArrayEquals(before, names);
    }

    @Test
    void swapLeavesTheOtherNamesUntouched() throws IOException {
        String[] names = namesFromFile();
        String[] before = names.clone();
        NameSorter.swap(names, 1, 4);

        assertEquals(before[4], names[1]);
        assertEquals(before[1], names[4]);
        for (int index = 0; index < names.length; index++) {
            if (index != 1 && index != 4) {
                assertEquals(before[index], names[index], "indeksi " + index);
            }
        }
        assertArrayEquals(sorted(before), sorted(names));
    }

    @Test
    void findMinIndexOnTheExampleFindsAaltonen() {
        String[] names = NameSorter.exampleNames();
        assertEquals(3, NameSorter.findMinIndex(names, 0));
        assertEquals("Aaltonen", names[3]);
    }

    @Test
    void findMinIndexMatchesArraysSortOnEverySuffix() throws IOException {
        String[] names = namesFromFile();
        assertEquals(30, names.length, "names-1000.txt näyttää head -n 30 -komennolla koko listan");

        for (int from = 0; from < names.length; from++) {
            int index = NameSorter.findMinIndex(names, from);
            String[] suffix = Arrays.copyOfRange(names, from, names.length);
            Arrays.sort(suffix, NameSorter.ORDER);

            assertTrue(index >= from && index < names.length, "from " + from + " -> " + index);
            assertEquals(suffix[0], names[index], "from " + from);
            for (int earlier = from; earlier < index; earlier++) {
                assertTrue(NameSorter.compare(names[earlier], names[index]) > 0,
                        "pienin ei ole ensimmäinen saman nimen paikka, from " + from);
            }
        }
    }

    @Test
    void findMinIndexIgnoresTheSortedPrefix() {
        String[] names = {"Aaltonen", "Virtanen", "Juslin", "Järvinen", "Pekkarinen", "Tenkanen"};
        assertEquals(2, NameSorter.findMinIndex(names, 1));
        assertEquals("Juslin", names[NameSorter.findMinIndex(names, 1)]);
        assertEquals(0, NameSorter.findMinIndex(names, 0));
    }

    @Test
    void selectionSortOrdersTheExampleLikeArraysSort() {
        String[] names = NameSorter.exampleNames();
        NameSorter.selectionSort(names);

        assertArrayEquals(sorted(NameSorter.exampleNames()), names);
        assertArrayEquals(new String[] {
            "Aaltonen", "Juslin", "Järvinen", "Pekkarinen", "Tenkanen", "Virtanen"
        }, names);
    }

    @Test
    void selectionSortOrdersTheNameFileLikeArraysSort() throws IOException {
        String[] names = namesFromFile();
        String[] expected = sorted(names);
        NameSorter.selectionSort(names);
        assertArrayEquals(expected, names);
    }

    @Test
    void selectionSortUsesFinnishLetterOrder() {
        String[] names = {"Öster", "Aalto", "Åberg", "Virtanen", "Äijö"};
        NameSorter.selectionSort(names);

        assertArrayEquals(sorted(new String[] {"Öster", "Aalto", "Åberg", "Virtanen", "Äijö"}), names);
        assertArrayEquals(new String[] {"Aalto", "Virtanen", "Åberg", "Äijö", "Öster"}, names);
    }

    @Test
    void selectionSortHandlesShortArraysDuplicatesAndReverseOrder() {
        String[] empty = {};
        NameSorter.selectionSort(empty);
        assertEquals(0, empty.length);

        String[] one = {"Juslin"};
        NameSorter.selectionSort(one);
        assertArrayEquals(new String[] {"Juslin"}, one);

        String[] two = {"Virtanen", "Aaltonen"};
        NameSorter.selectionSort(two);
        assertArrayEquals(sorted(new String[] {"Virtanen", "Aaltonen"}), two);

        String[] duplicates = {"Mäki", "Mäki", "Aalto", "Mäki"};
        NameSorter.selectionSort(duplicates);
        assertArrayEquals(sorted(new String[] {"Mäki", "Mäki", "Aalto", "Mäki"}), duplicates);

        String[] reverse = {"Virtanen", "Tenkanen", "Pekkarinen", "Järvinen", "Juslin", "Aaltonen"};
        NameSorter.selectionSort(reverse);
        assertArrayEquals(sorted(new String[] {
            "Virtanen", "Tenkanen", "Pekkarinen", "Järvinen", "Juslin", "Aaltonen"
        }), reverse);

        String[] ready = {"Aalto", "Juslin", "Virtanen"};
        NameSorter.selectionSort(ready);
        assertArrayEquals(new String[] {"Aalto", "Juslin", "Virtanen"}, ready);
    }

    @Test
    void writeNamesRoundTripKeepsFinnishLetters() throws IOException {
        Path file = Files.createTempFile("names", ".txt");
        try {
            String[] names = NameSorter.exampleNames();
            NameSorter.writeNames(file, names);
            assertArrayEquals(names, NameSorter.readNames(file));
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static String[] namesFromFile() throws IOException {
        return NameSorter.readNames(Path.of("names-1000.txt"));
    }

    private static String[] sorted(String[] names) {
        String[] copy = Arrays.copyOf(names, names.length);
        Arrays.sort(copy, NameSorter.ORDER);
        return copy;
    }
}
