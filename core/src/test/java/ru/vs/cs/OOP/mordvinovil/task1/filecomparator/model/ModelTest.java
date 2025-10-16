package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.enums.DifferenceType;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование моделей данных")
class ModelTest {

    @Test
    @DisplayName("Тестирование LineDifference")
    void testLineDifference() {
        List<WordDifference> wordDiffs = Collections.singletonList(
            new WordDifference(0, "old", "new")
        );

        LineDifference lineDiff = new LineDifference(1, "old line", "new line",
            wordDiffs, DifferenceType.MODIFIED);

        assertEquals(1, lineDiff.getLineNumber());
        assertEquals("old line", lineDiff.getLineFile1());
        assertEquals("new line", lineDiff.getLineFile2());
        assertEquals(wordDiffs, lineDiff.getWordDifferences());
        assertEquals(DifferenceType.MODIFIED, lineDiff.getType());
    }

    @Test
    @DisplayName("Тестирование WordDifference")
    void testWordDifference() {
        WordDifference wordDiff = new WordDifference(2, "hello", "world");

        assertEquals(2, wordDiff.getPosition());
        assertEquals("hello", wordDiff.getFile1Word());
        assertEquals("world", wordDiff.getFile2Word());
    }

    @Test
    @DisplayName("Тестирование ComparisonResult конструкторов")
    void testComparisonResultConstructors() {
        ComparisonResult result1 = new ComparisonResult(false, 10, 5, Collections.emptyList());
        assertFalse(result1.isIdentical());
        assertEquals(10, result1.getTotalLinesFile1());
        assertEquals(5, result1.getTotalLinesFile2());
        assertNotNull(result1.getLineDifference());

        ComparisonResult result2 = new ComparisonResult(true);
        assertTrue(result2.isIdentical());
    }

    @Test
    @DisplayName("Тестирование FileContent")
    void testFileContent() {
        FileContent fileContent = new FileContent("test.txt");
        fileContent.addTextContent("line1");
        fileContent.addTextContent("line2");

        assertTrue(fileContent.toString().contains("test.txt"));
        assertEquals(2, fileContent.getTextContent().size());
        assertEquals("line1", fileContent.getTextContent().get(0));
    }
}
