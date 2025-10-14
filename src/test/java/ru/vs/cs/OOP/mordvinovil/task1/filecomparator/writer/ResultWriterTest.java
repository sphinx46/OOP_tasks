package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.writer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.ComparisonResult;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.LineDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.WordDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.enums.DifferenceType;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование ResultWriter")
class ResultWriterTest {

    private final ResultWriter resultWriter = new ResultWriter();

    @Test
    @DisplayName("Запись в консоль для идентичных файлов")
    void testWriteToConsole_IdenticalFiles() {
        ComparisonResult result = new ComparisonResult(true, 3, 3, Collections.emptyList());

        assertDoesNotThrow(() -> resultWriter.writeToConsole(result));
    }

    @Test
    @DisplayName("Запись в консоль для различных файлов")
    void testWriteToConsole_DifferentFiles() {
        List<WordDifference> wordDiffs = Collections.singletonList(
            new WordDifference(0, "old", "new")
        );
        List<LineDifference> lineDiffs = Collections.singletonList(
            new LineDifference(0, "old line", "new line", wordDiffs, DifferenceType.MODIFIED)
        );
        ComparisonResult result = new ComparisonResult(false, 1, 1, lineDiffs);

        assertDoesNotThrow(() -> resultWriter.writeToConsole(result));
    }

    @Test
    @DisplayName("Запись в консоль для null результата")
    void testWriteToConsole_NullResult() {
        assertDoesNotThrow(() -> resultWriter.writeToConsole(null));
    }

    @Test
    @DisplayName("Запись в файл для идентичных файлов")
    void testWriteToFile_IdenticalFiles(@TempDir Path tempDir) throws IOException {
        Path outputFile = tempDir.resolve("output.txt");
        ComparisonResult result = new ComparisonResult(true, 2, 2, Collections.emptyList());

        resultWriter.writeToFile(result, outputFile.toString());

        assertTrue(outputFile.toFile().exists());
        assertTrue(outputFile.toFile().length() > 0);
    }

    @Test
    @DisplayName("Запись в файл для различных файлов")
    void testWriteToFile_DifferentFiles(@TempDir Path tempDir) throws IOException {
        Path outputFile = tempDir.resolve("output.txt");
        List<WordDifference> wordDiffs = Arrays.asList(
            new WordDifference(0, "removed", null),
            new WordDifference(1, "changed", "modified")
        );
        List<LineDifference> lineDiffs = Arrays.asList(
            new LineDifference(0, "line1", "line1 modified", wordDiffs, DifferenceType.MODIFIED),
            new LineDifference(1, null, "added line", Collections.emptyList(), DifferenceType.ADDED)
        );
        ComparisonResult result = new ComparisonResult(false, 1, 2, lineDiffs);

        resultWriter.writeToFile(result, outputFile.toString());

        assertTrue(outputFile.toFile().exists());
        assertTrue(outputFile.toFile().length() > 0);
    }
}
