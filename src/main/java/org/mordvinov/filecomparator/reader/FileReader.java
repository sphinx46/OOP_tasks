package org.mordvinov.filecomparator.reader;

import org.mordvinov.filecomparator.model.FileContent;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class FileReader {
    public static FileContent readFile(File file) {
        FileContent fileContent = new FileContent(file.getAbsolutePath());

        try {
            List<String> lines = Files.readAllLines(file.toPath());
            for (String line : lines) {
                fileContent.addTextContent(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return fileContent;
    }
}
