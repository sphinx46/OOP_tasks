package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.reader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.FileContent;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тестирование FileReader")
class FileReaderTest {

    @Test
    @DisplayName("Чтение файла с содержимым")
    void testReadFileWithContent(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("test.txt");
        List<String> lines = Arrays.asList("Line 1", "Line 2", "Line 3");
        Files.write(testFile, lines);

        FileContent fileContent = FileReader.readFile(testFile.toFile());

        assertNotNull(fileContent);
        assertTrue(fileContent.toString().contains("test.txt"));
        assertEquals(3, fileContent.getTextContent().size());
        assertEquals("Line 1", fileContent.getTextContent().get(0));
        assertEquals("Line 2", fileContent.getTextContent().get(1));
        assertEquals("Line 3", fileContent.getTextContent().get(2));
    }

    @Test
    @DisplayName("Чтение пустого файла")
    void testReadEmptyFile(@TempDir Path tempDir) throws IOException {
        Path emptyFile = tempDir.resolve("empty.txt");
        Files.createFile(emptyFile);

        FileContent fileContent = FileReader.readFile(emptyFile.toFile());

        assertNotNull(fileContent);
        assertTrue(fileContent.getTextContent().isEmpty());
        assertTrue(fileContent.toString().contains("empty.txt"));
    }

    @Test
    @DisplayName("Чтение файла с пробелами и пустыми строками")
    void testReadFileWithWhitespace(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("whitespace.txt");
        List<String> lines = Arrays.asList("  leading spaces",
            "trailing spaces  ", "",
            "    ",
            "normal line");
        Files.write(testFile, lines);

        FileContent fileContent = FileReader.readFile(testFile.toFile());

        assertEquals(5, fileContent.getTextContent().size());
        assertEquals("  leading spaces", fileContent.getTextContent().get(0));
        assertEquals("trailing spaces  ", fileContent.getTextContent().get(1));
        assertEquals("", fileContent.getTextContent().get(2));
        assertEquals("    ", fileContent.getTextContent().get(3));
        assertEquals("normal line", fileContent.getTextContent().get(4));
    }

    @Test
    @DisplayName("Чтение файла с специальными символами")
    void testReadFileWithSpecialCharacters(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("special.txt");
        List<String> lines = Arrays.asList("Line with tabs\t\t",
            "Line with\\nnewline",
            "Unicode: ñáéíóú",
            "Symbols: !@#$%^&*()");
        Files.write(testFile, lines);

        FileContent fileContent = FileReader.readFile(testFile.toFile());

        assertEquals(4, fileContent.getTextContent().size());
        assertEquals("Line with tabs\t\t", fileContent.getTextContent().get(0));
        assertEquals("Line with\\nnewline", fileContent.getTextContent().get(1));
        assertEquals("Unicode: ñáéíóú", fileContent.getTextContent().get(2));
        assertEquals("Symbols: !@#$%^&*()", fileContent.getTextContent().get(3));
    }

    @ParameterizedTest
    @ValueSource(strings = {"utf8.txt", "test.file", "document.pdf.txt", "file with spaces.txt"})
    @DisplayName("Чтение файлов с разными именами")
    void testReadFilesWithDifferentNames(String fileName, @TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve(fileName);
        List<String> lines = Collections.singletonList("content");
        Files.write(testFile, lines);

        FileContent fileContent = FileReader.readFile(testFile.toFile());

        assertNotNull(fileContent);
        assertEquals(1, fileContent.getTextContent().size());
        assertTrue(fileContent.toString().contains(fileName));
    }

    @Test
    @DisplayName("Чтение несуществующего файла")
    void testReadNonExistentFile() {
        File nonExistentFile = new File("non_exist_file.txt");

        assertThrows(RuntimeException.class, () -> {
            FileReader.readFile(nonExistentFile);
        });
    }

    @Test
    @DisplayName("Чтение файла без прав доступа")
    void testReadFileWithoutPermissions(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("no_access.txt");
        Files.write(testFile, Collections.singletonList("content"));

        if (testFile.toFile().setReadable(false)) {
            assertThrows(RuntimeException.class, () -> {
                FileReader.readFile(testFile.toFile());
            });

            testFile.toFile().setReadable(true);
        }
    }

    @Test
    @DisplayName("Чтение null файла")
    void testReadNullFile() {
        assertThrows(NullPointerException.class, () -> {
            FileReader.readFile(null);
        });
    }

    @Test
    @DisplayName("Чтение директории вместо файла")
    void testReadDirectoryInsteadOfFile(@TempDir Path tempDir) {
        File directory = tempDir.toFile();

        assertThrows(RuntimeException.class, () -> {
            FileReader.readFile(directory);
        });
    }

    @Test
    @DisplayName("Проверка абсолютного пути в FileContent")
    void testAbsolutePathInFileContent(@TempDir Path tempDir) throws IOException {
        Path testFile = tempDir.resolve("path_test.txt");
        Files.write(testFile, Collections.singletonList("test content"));

        FileContent fileContent = FileReader.readFile(testFile.toFile());

        String absolutePath = fileContent.toString();
        assertTrue(absolutePath.contains(testFile.getFileName().toString()));
        assertTrue(absolutePath.contains(tempDir.toString()));
    }

    @Test
    @DisplayName("Чтение большого файла")
    void testReadLargeFile(@TempDir Path tempDir) throws IOException {
        Path largeFile = tempDir.resolve("large.txt");

        StringBuilder content = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            content.append("Line ").append(i).append("\n");
        }
        Files.write(largeFile, content.toString().getBytes());

        FileContent fileContent = FileReader.readFile(largeFile.toFile());

        assertEquals(1000, fileContent.getTextContent().size());
        assertEquals("Line 0", fileContent.getTextContent().get(0));
        assertEquals("Line 999", fileContent.getTextContent().get(999));
    }
}
