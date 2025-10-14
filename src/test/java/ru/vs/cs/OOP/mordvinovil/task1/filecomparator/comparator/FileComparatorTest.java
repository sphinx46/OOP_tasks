package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.comparator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullSource;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.ComparisonResult;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.FileContent;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.LineDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.enums.DifferenceType;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.WordDifference;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.params.provider.Arguments.arguments;

@DisplayName("Тестирование компаратора текстовых файлов")
class FileComparatorTest {

    private FileComparator fileComparator;

    @BeforeEach
    void setUp() {
        fileComparator = new FileComparator();
    }

    @Test
    @DisplayName("Проверка идентичных файлов")
    void testCheckIsIdentical_IdenticalFiles() {
        FileContent file1 = createFileContent("file1.txt", "line1", "line2", "line3");
        FileContent file2 = createFileContent("file2.txt", "line1", "line2", "line3");

        ComparisonResult result = fileComparator.checkIsIdentical(file1, file2);

        assertTrue(result.isIdentical());
    }

    @Test
    @DisplayName("Проверка неидентичных файлов (разное количество строк)")
    void testCheckIsIdentical_DifferentNumberOfLines() {
        FileContent file1 = createFileContent("file1.txt", "line1", "line2");
        FileContent file2 = createFileContent("file2.txt", "line1", "line2", "line3");

        ComparisonResult result = fileComparator.checkIsIdentical(file1, file2);

        assertFalse(result.isIdentical());
    }

    @Test
    @DisplayName("Проверка неидентичных файлов (разное содержимое)")
    void testCheckIsIdentical_DifferentContent() {
        FileContent file1 = createFileContent("file1.txt", "line1", "line2");
        FileContent file2 = createFileContent("file2.txt", "line1", "different");

        ComparisonResult result = fileComparator.checkIsIdentical(file1, file2);

        assertFalse(result.isIdentical());
    }

    @ParameterizedTest
    @NullSource
    @DisplayName("Проверка с null файлами")
    void testCheckIsIdentical_NullFiles(FileContent nullFile) {
        FileContent validFile = createFileContent("valid.txt", "content");

        ComparisonResult result1 = fileComparator.checkIsIdentical(nullFile, validFile);
        ComparisonResult result2 = fileComparator.checkIsIdentical(validFile, nullFile);
        ComparisonResult result3 = fileComparator.checkIsIdentical(null, null);

        assertFalse(result1.isIdentical());
        assertFalse(result2.isIdentical());
        assertFalse(result3.isIdentical());
    }


    @ParameterizedTest
    @MethodSource("provideDetermineTypeTestCases")
    @DisplayName("Определение типа различия строк")
    void testDetermineType(String line1, String line2, DifferenceType expectedType) {
        DifferenceType actualType = fileComparator.determineType(line1, line2);
        assertEquals(expectedType, actualType);
    }

    private static Stream<Arguments> provideDetermineTypeTestCases() {
        return Stream.of(
            arguments(null, null, DifferenceType.IDENTICAL),
            arguments(null, "text", DifferenceType.ADDED),
            arguments("text", null, DifferenceType.REMOVED),
            arguments("same", "same", DifferenceType.IDENTICAL),
            arguments("text1", "text2", DifferenceType.MODIFIED),
            arguments("", "", DifferenceType.IDENTICAL),
            arguments("", "not empty", DifferenceType.MODIFIED),
            arguments("   ", "   ", DifferenceType.IDENTICAL),
            arguments("word", "word ", DifferenceType.MODIFIED)
        );
    }

    @Test
    @DisplayName("Сравнение идентичных файлов")
    void testFileCompare_IdenticalFiles() {
        FileContent file1 = createFileContent("file1.txt", "Hello world", "Test line");
        FileContent file2 = createFileContent("file2.txt", "Hello world", "Test line");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertTrue(result.isIdentical());
        assertEquals(2, result.getTotalLinesFile1());
        assertEquals(2, result.getTotalLinesFile2());
        assertTrue(result.getLineDifference().stream()
            .allMatch(diff -> diff.getType() == DifferenceType.IDENTICAL));
    }

    @Test
    @DisplayName("Сравнение файлов с добавленными строками")
    void testFileCompare_AddedLines() {
        FileContent file1 = createFileContent("file1.txt", "line1", "line2");
        FileContent file2 = createFileContent("file2.txt", "line1", "line2", "line3");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertFalse(result.isIdentical());
        assertEquals(2, result.getTotalLinesFile1());
        assertEquals(3, result.getTotalLinesFile2());

        List<LineDifference> differences = result.getLineDifference();
        assertEquals(3, differences.size());

        assertEquals(DifferenceType.IDENTICAL, differences.get(0).getType());
        assertEquals(DifferenceType.IDENTICAL, differences.get(1).getType());
        assertEquals(DifferenceType.ADDED, differences.get(2).getType());
        assertEquals("line3", differences.get(2).getLineFile2());
    }

    @Test
    @DisplayName("Сравнение файлов с удаленными строками")
    void testFileCompare_RemovedLines() {
        FileContent file1 = createFileContent("file1.txt", "line1", "line2", "line3");
        FileContent file2 = createFileContent("file2.txt", "line1", "line2");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertFalse(result.isIdentical());
        assertEquals(3, result.getTotalLinesFile1());
        assertEquals(2, result.getTotalLinesFile2());

        List<LineDifference> differences = result.getLineDifference();
        assertEquals(3, differences.size());

        assertEquals(DifferenceType.IDENTICAL, differences.get(0).getType());
        assertEquals(DifferenceType.IDENTICAL, differences.get(1).getType());
        assertEquals(DifferenceType.REMOVED, differences.get(2).getType());
        assertEquals("line3", differences.get(2).getLineFile1());
    }

    @Test
    @DisplayName("Сравнение файлов с измененными строками")
    void testFileCompare_ModifiedLines() {
        FileContent file1 = createFileContent("file1.txt", "Hello world", "Original text");
        FileContent file2 = createFileContent("file2.txt", "Hello world", "Modified text");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertFalse(result.isIdentical());

        List<LineDifference> differences = result.getLineDifference();
        assertEquals(2, differences.size());

        assertEquals(DifferenceType.IDENTICAL, differences.get(0).getType());
        assertEquals(DifferenceType.MODIFIED, differences.get(1).getType());
        assertEquals("Original text", differences.get(1).getLineFile1());
        assertEquals("Modified text", differences.get(1).getLineFile2());
    }

    @Test
    @DisplayName("Сравнение файлов с различиями в словах")
    void testFileCompare_WordDifferences() {
        FileContent file1 = createFileContent("file1.txt", "Hello world test");
        FileContent file2 = createFileContent("file2.txt", "Hello beautiful world");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertFalse(result.isIdentical());

        LineDifference difference = result.getLineDifference().get(0);
        assertEquals(DifferenceType.MODIFIED, difference.getType());

        List<WordDifference> wordDifferences = difference.getWordDifferences();
        assertEquals(3, wordDifferences.size());

        assertEquals("Hello", wordDifferences.get(0).getFile1Word());
        assertEquals("Hello", wordDifferences.get(0).getFile2Word());

        assertEquals("world", wordDifferences.get(1).getFile1Word());
        assertEquals("beautiful", wordDifferences.get(1).getFile2Word());

        assertEquals("test", wordDifferences.get(2).getFile1Word());
        assertEquals("world", wordDifferences.get(2).getFile2Word());
    }

    @Test
    @DisplayName("Сравнение пустых файлов")
    void testFileCompare_EmptyFiles() {
        FileContent file1 = createFileContent("file1.txt");
        FileContent file2 = createFileContent("file2.txt");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertTrue(result.isIdentical());
        assertEquals(0, result.getTotalLinesFile1());
        assertEquals(0, result.getTotalLinesFile2());
        assertTrue(result.getLineDifference().isEmpty());
    }

    @Test
    @DisplayName("Сравнение файлов с пробелами и пустыми строками")
    void testFileCompare_WhitespaceAndEmptyLines() {
        FileContent file1 = createFileContent("file1.txt", "  Hello  world  ", "", "end");
        FileContent file2 = createFileContent("file2.txt", "Hello world", " ", "end");

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertFalse(result.isIdentical());

        List<LineDifference> differences = result.getLineDifference();
        assertEquals(3, differences.size());

        assertEquals(DifferenceType.MODIFIED, differences.get(0).getType());
        assertEquals(DifferenceType.MODIFIED, differences.get(1).getType());
        assertEquals(DifferenceType.IDENTICAL, differences.get(2).getType());
    }

    @ParameterizedTest
    @MethodSource("provideComplexComparisonTestCases")
    @DisplayName("Комплексное сравнение файлов с различными сценариями")
    void testFileCompare_ComplexScenarios(String[] lines1, String[] lines2,
                                          int expectedTotal1, int expectedTotal2,
                                          boolean expectedIdentical, int expectedDifferences) {
        FileContent file1 = createFileContent("file1.txt", lines1);
        FileContent file2 = createFileContent("file2.txt", lines2);

        ComparisonResult result = fileComparator.fileCompare(file1, file2);

        assertEquals(expectedIdentical, result.isIdentical());
        assertEquals(expectedTotal1, result.getTotalLinesFile1());
        assertEquals(expectedTotal2, result.getTotalLinesFile2());

        if (!expectedIdentical) {
            long actualDifferences = result.getLineDifference().stream()
                .filter(diff -> diff.getType() != DifferenceType.IDENTICAL)
                .count();
            assertEquals(expectedDifferences, actualDifferences);
        }
    }

    private static Stream<Arguments> provideComplexComparisonTestCases() {
        return Stream.of(
            arguments(
                new String[]{"line1", "line2", "line3"},
                new String[]{"line1", "modified", "line3"},
                3, 3, false, 1
            ),
            arguments(
                new String[]{"a", "b", "c"},
                new String[]{"a", "b", "c", "d"},
                3, 4, false, 1
            ),
            arguments(
                new String[]{"1", "2", "3", "4"},
                new String[]{"1", "2"},
                4, 2, false, 2
            ),
            arguments(
                new String[]{"same", "same"},
                new String[]{"same", "same"},
                2, 2, true, 0
            ),
            arguments(
                new String[]{},
                new String[]{"only"},
                0, 1, false, 1
            )
        );
    }

    private FileContent createFileContent(String filePath, String... lines) {
        FileContent fileContent = new FileContent(filePath);
        for (String line : lines) {
            fileContent.addTextContent(line);
        }
        return fileContent;
    }
}
