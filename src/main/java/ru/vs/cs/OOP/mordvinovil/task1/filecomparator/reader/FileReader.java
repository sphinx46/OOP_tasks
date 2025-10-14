package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.reader;

import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.FileContent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class FileReader {
    private static final Logger logger = LoggerFactory.getLogger(FileReader.class);

    public static FileContent readFile(File file) {
        logger.debug("Начало чтения файла: {}", file.getAbsolutePath());

        FileContent fileContent = new FileContent(file.getAbsolutePath());

        try {
            List<String> lines = Files.readAllLines(file.toPath());

            for (String line : lines) {
                fileContent.addTextContent(line);
            }
            logger.info("Успешно прочитано {} строк из файла: {}",
                lines.size(), file.getName());

        } catch (IOException e) {
            logger.error("Ошибка чтения файла: {}", file.getAbsolutePath(), e);
            throw new RuntimeException("Не удалось прочитать файл: " + file.getName(), e);
        }
        return fileContent;
    }
}
