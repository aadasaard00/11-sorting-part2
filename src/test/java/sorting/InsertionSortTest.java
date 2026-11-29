package sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 2: lisäysaskel ja lisäyslajittelu.
 * Testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi.
 */
@Timeout(10)
public class InsertionSortTest {

    @Test
    void insertionStepPlacesJuslinBeforeJarvinen() {
        String[] names = NameSorter.exampleNames();

        NameSorter.insertionStep(names, 1);
        assertArrayEquals(new String[] {
            "Järvinen", "Virtanen", "Juslin", "Aaltonen", "Pekkarinen", "Tenkanen"
        }, names);

        NameSorter.insertionStep(names, 2);
        assertArrayEquals(new String[] {
            "Juslin", "Järvinen", "Virtanen", "Aaltonen", "Pekkarinen", "Tenkanen"
        }, names);
        assertArrayEquals(sorted(new String[] {"Järvinen", "Virtanen", "Juslin"}),
                Arrays.copyOf(names, 3));
    }

    @Test
    void insertionStepMatchesArraysSortOnThePrefixAndKeepsTheTail() throws IOException {
        String[] original = namesFromFile();
        String[] names = original.clone();

        for (int index = 1; index < names.length; index++) {
            String[] tail = Arrays.copyOfRange(names, index + 1, names.length);
            NameSorter.insertionStep(names, index);

            String[] prefix = Arrays.copyOfRange(names, 0, index + 1);
            String[] expectedPrefix = Arrays.copyOfRange(original, 0, index + 1);
            Arrays.sort(expectedPrefix, NameSorter.ORDER);
            assertArrayEquals(expectedPrefix, prefix, "askel " + index);
            assertArrayEquals(tail, Arrays.copyOfRange(names, index + 1, names.length),
                    "häntä askelen " + index + " jälkeen");
        }
        assertArrayEquals(sorted(original), names);
    }

    @Test
    void insertionSortOrdersTheExampleLikeArraysSort() {
        String[] names = NameSorter.exampleNames();
        NameSorter.insertionSort(names);

        assertArrayEquals(sorted(NameSorter.exampleNames()), names);
        assertArrayEquals(new String[] {
            "Aaltonen", "Juslin", "Järvinen", "Pekkarinen", "Tenkanen", "Virtanen"
        }, names);
    }

    @Test
    void insertionSortOrdersTheNameFileLikeArraysSort() throws IOException {
        String[] names = namesFromFile();
        assertEquals(30, names.length);
        String[] expected = sorted(names);
        NameSorter.insertionSort(names);
        assertArrayEquals(expected, names);
    }

    @Test
    void insertionSortUsesFinnishLetterOrder() {
        String[] names = {"Öster", "Aalto", "Åberg", "Virtanen", "Äijö"};
        NameSorter.insertionSort(names);

        assertArrayEquals(sorted(new String[] {"Öster", "Aalto", "Åberg", "Virtanen", "Äijö"}), names);
        assertArrayEquals(new String[] {"Aalto", "Virtanen", "Åberg", "Äijö", "Öster"}, names);
    }

    @Test
    void insertionSortHandlesShortArraysDuplicatesAndReverseOrder() {
        String[] empty = {};
        NameSorter.insertionSort(empty);
        assertEquals(0, empty.length);

        String[] one = {"Juslin"};
        NameSorter.insertionSort(one);
        assertArrayEquals(new String[] {"Juslin"}, one);

        String[] two = {"Virtanen", "Aaltonen"};
        NameSorter.insertionSort(two);
        assertArrayEquals(sorted(new String[] {"Virtanen", "Aaltonen"}), two);

        String[] duplicates = {"Mäki", "Mäki", "Aalto", "Mäki"};
        NameSorter.insertionSort(duplicates);
        assertArrayEquals(sorted(new String[] {"Mäki", "Mäki", "Aalto", "Mäki"}), duplicates);

        String[] reverse = {"Virtanen", "Tenkanen", "Pekkarinen", "Järvinen", "Juslin", "Aaltonen"};
        NameSorter.insertionSort(reverse);
        assertArrayEquals(sorted(new String[] {
            "Virtanen", "Tenkanen", "Pekkarinen", "Järvinen", "Juslin", "Aaltonen"
        }), reverse);

        String[] ready = {"Aalto", "Juslin", "Virtanen"};
        NameSorter.insertionSort(ready);
        assertArrayEquals(new String[] {"Aalto", "Juslin", "Virtanen"}, ready);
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
