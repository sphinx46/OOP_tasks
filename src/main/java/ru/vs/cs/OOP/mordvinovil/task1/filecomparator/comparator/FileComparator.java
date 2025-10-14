package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.comparator;

import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.ComparisonResult;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.enums.DifferenceType;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.LineDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.WordDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.FileContent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class FileComparator {
    private static final Logger logger = LoggerFactory.getLogger(FileComparator.class);

    public ComparisonResult fileCompare(FileContent file1, FileContent file2) {
        logger.debug("Начало сравнения файлов");

        if (file1 == null || file2 == null) {
            logger.warn("Один или оба файла null");
            return new ComparisonResult(false);
        }

        List<LineDifference> lineDifferences = new ArrayList<>();
        ComparisonResult checkIsIdentical = checkIsIdentical(file1, file2);

        List<String> linesFile1 = file1.getTextContent();
        List<String> linesFile2 = file2.getTextContent();

        logger.info("Сравнение файлов: {} строк vs {} строк",
            linesFile1.size(), linesFile2.size());

        int maxLength = Math.max(linesFile1.size(), linesFile2.size());
        logger.debug("Максимальное количество строк для сравнения: {}", maxLength);

        int diffCount = 0;
        for (int i = 0; i < maxLength; i++) {
            String line1 = i < linesFile1.size() ? linesFile1.get(i) : null;
            String line2 = i < linesFile2.size() ? linesFile2.get(i) : null;

            String[] words1 = (line1 != null) ? line1.split("\\s+") : new String[0];
            String[] words2 = (line2 != null) ? line2.split("\\s+") : new String[0];

            LineDifference lineDifference = new LineDifference(i, line1, line2,
                findWordDifferences(words1, words2), determineType(line1, line2));

            lineDifferences.add(lineDifference);

            if (lineDifference.getType() != DifferenceType.IDENTICAL) {
                diffCount++;
                logger.debug("Различие в строке {}: {}", i + 1, lineDifference.getType());
            }
        }

        int totalLinesFile1 = linesFile1.size();
        int totalLinesFile2 = linesFile2.size();

        if (checkIsIdentical.isIdentical()) {
            logger.info("Файлы идентичны. Строк: {}", totalLinesFile1);
            return new ComparisonResult(true, totalLinesFile1, totalLinesFile2,
                new ArrayList<>());
        }

        logger.info("Сравнение завершено. Найдено различий: {} из {} строк",
            diffCount, maxLength);
        return new ComparisonResult(false, totalLinesFile1, totalLinesFile2, lineDifferences);
    }

    public ComparisonResult checkIsIdentical(FileContent file1, FileContent file2) {
        logger.trace("Проверка идентичности файлов");

        if (file1 == null || file2 == null) {
            logger.debug("Файлы не идентичны: один или оба null");
            return new ComparisonResult(false);
        }

        List<String> content1 = file1.getTextContent();
        List<String> content2 = file2.getTextContent();

        if (content1.size() != content2.size()) {
            logger.debug("Файлы не идентичны: разное количество строк ({} vs {})",
                content1.size(), content2.size());
            return new ComparisonResult(false);
        }

        for (int i = 0; i < content1.size(); i++) {
            if (!content1.get(i).equals(content2.get(i))) {
                logger.debug("Файлы не идентичны: различие в строке {}", i + 1);
                return new ComparisonResult(false);
            }
        }

        logger.debug("Файлы идентичны");
        return new ComparisonResult(true);
    }

    public DifferenceType determineType(String line1, String line2) {
        DifferenceType type;
        if (line1 == null && line2 == null) {
            type = DifferenceType.IDENTICAL;
        } else if (line1 == null) {
            type = DifferenceType.ADDED;
        } else if (line2 == null) {
            type = DifferenceType.REMOVED;
        } else if (line1.equals(line2)) {
            type = DifferenceType.IDENTICAL;
        } else {
            type = DifferenceType.MODIFIED;
        }

        logger.trace("Определен тип различия: {} для строк", type);
        return type;
    }

    private List<WordDifference> findWordDifferences(String[] words1, String[] words2) {
        logger.trace("Поиск различий в словах. Слов: {} vs {}",
            words1.length, words2.length);

        List<WordDifference> wordDifferences = new ArrayList<>();
        int maxLength = Math.max(words1.length, words2.length);

        for (int i = 0; i < maxLength; i++) {
            String word1 = i < words1.length ? words1[i] : null;
            String word2 = i < words2.length ? words2[i] : null;

            wordDifferences.add(new WordDifference(i, word1, word2));

            if (word1 == null && word2 != null) {
                logger.trace("Добавлено слово {}: '{}'", i + 1, word2);
            } else if (word2 == null && word1 != null) {
                logger.trace("Удалено слово {}: '{}'", i + 1, word1);
            } else if (word1 != null && word2 != null && !word1.equals(word2)) {
                logger.trace("Изменено слово {}: '{}' -> '{}'", i + 1, word1, word2);
            }
        }
        return wordDifferences;
    }
}
