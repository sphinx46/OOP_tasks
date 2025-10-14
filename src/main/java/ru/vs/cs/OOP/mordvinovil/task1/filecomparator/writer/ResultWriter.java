package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.writer;

import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.ComparisonResult;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.LineDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model.WordDifference;
import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.enums.DifferenceType;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ResultWriter {

    public void writeToConsole(ComparisonResult result) {
        if (result == null) {
            System.out.println("Результат сравнения: null");
            return;
        }

        printSummary(result);

        if (!result.isIdentical()) {
            printDetailedDifferences(result);
        }
    }

    public void writeToFile(ComparisonResult result, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(filename)))) {
            writeSummary(writer, result);

            if (!result.isIdentical()) {
                writeDetailedDifferences(writer, result);
            }
        }
    }

    private void printSummary(ComparisonResult result) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           РЕЗУЛЬТАТ СРАВНЕНИЯ        ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf ("║ Файлы идентичны: %-18s ║\n", result.isIdentical() ? "ДА" : "НЕТ");
        System.out.printf ("║ Строк в файле 1: %-18d ║\n", result.getTotalLinesFile1());
        System.out.printf ("║ Строк в файле 2: %-18d ║\n", result.getTotalLinesFile2());
        System.out.println("╚══════════════════════════════════════╝");
    }

    private void printDetailedDifferences(ComparisonResult result) {
        System.out.println("\n════════════════ ДЕТАЛЬНЫЕ РАЗЛИЧИЯ ════════════════");

        List<LineDifference> differences = result.getLineDifference();
        for (LineDifference diff : differences) {
            if (diff.getType() != DifferenceType.IDENTICAL) {
                printLineDifference(diff);
            }
        }
    }

    private void printLineDifference(LineDifference diff) {
        System.out.printf("\n📝 СТРОКА %d: %s%n", diff.getLineNumber() + 1, getTypeDescription(diff.getType()));

        switch (diff.getType()) {
            case ADDED:
                System.out.printf("   ➕ Добавлено: \"%s\"%n", diff.getLineFile2());
                break;
            case REMOVED:
                System.out.printf("   ➖ Удалено: \"%s\"%n", diff.getLineFile1());
                break;
            case MODIFIED:
                System.out.printf("   🔄 Изменено: \"%s\" -> \"%s\"%n",
                    diff.getLineFile1(), diff.getLineFile2());
                printWordDifferences(diff);
                break;
        }
    }

    private void printWordDifferences(LineDifference diff) {
        List<WordDifference> wordDiffs = diff.getWordDifferences();
        if (wordDiffs != null && !wordDiffs.isEmpty()) {
            System.out.println("   📍 Различия в словах:");
            for (WordDifference wordDiff : wordDiffs) {
                if (wordDiff.getFile1Word() == null && wordDiff.getFile2Word() != null) {
                    System.out.printf("      ➕ Слово %d: добавлено \"%s\"%n",
                        wordDiff.getPosition() + 1, wordDiff.getFile2Word());
                } else if (wordDiff.getFile2Word() == null && wordDiff.getFile1Word() != null) {
                    System.out.printf("      ➖ Слово %d: удалено \"%s\"%n",
                        wordDiff.getPosition() + 1, wordDiff.getFile1Word());
                } else if (wordDiff.getFile1Word() != null && wordDiff.getFile2Word() != null &&
                    !wordDiff.getFile1Word().equals(wordDiff.getFile2Word())) {
                    System.out.printf("      🔄 Слово %d: \"%s\" -> \"%s\"%n",
                        wordDiff.getPosition() + 1, wordDiff.getFile1Word(), wordDiff.getFile2Word());
                }
            }
        }
    }

    private void writeSummary(PrintWriter writer, ComparisonResult result) {
        writer.println("РЕЗУЛЬТАТ СРАВНЕНИЯ ТЕКСТОВЫХ ФАЙЛОВ");
        writer.println("=====================================");
        writer.printf("Файлы идентичны: %s%n", result.isIdentical() ? "ДА" : "НЕТ");
        writer.printf("Строк в файле 1: %d%n", result.getTotalLinesFile1());
        writer.printf("Строк в файле 2: %d%n", result.getTotalLinesFile2());
        writer.println();
    }

    private void writeDetailedDifferences(PrintWriter writer, ComparisonResult result) {
        writer.println("ДЕТАЛЬНЫЕ РАЗЛИЧИЯ:");
        writer.println("===================");

        List<LineDifference> differences = result.getLineDifference();
        for (LineDifference diff : differences) {
            if (diff.getType() != DifferenceType.IDENTICAL) {
                writeLineDifference(writer, diff);
            }
        }
    }

    private void writeLineDifference(PrintWriter writer, LineDifference diff) {
        writer.printf("Строка %d: %s%n", diff.getLineNumber() + 1, getTypeDescription(diff.getType()));

        switch (diff.getType()) {
            case ADDED:
                writer.printf("   Добавлено: \"%s\"%n", diff.getLineFile2());
                break;
            case REMOVED:
                writer.printf("   Удалено: \"%s\"%n", diff.getLineFile1());
                break;
            case MODIFIED:
                writer.printf("   Изменено: \"%s\" -> \"%s\"%n",
                    diff.getLineFile1(), diff.getLineFile2());
                writeWordDifferences(writer, diff);
                break;
        }
        writer.println();
    }

    private void writeWordDifferences(PrintWriter writer, LineDifference diff) {
        List<WordDifference> wordDiffs = diff.getWordDifferences();
        if (wordDiffs != null && !wordDiffs.isEmpty()) {
            writer.println("   Различия в словах:");
            for (WordDifference wordDiff : wordDiffs) {
                if (wordDiff.getFile1Word() == null && wordDiff.getFile2Word() != null) {
                    writer.printf("      Слово %d: добавлено \"%s\"%n",
                        wordDiff.getPosition() + 1, wordDiff.getFile2Word());
                } else if (wordDiff.getFile2Word() == null && wordDiff.getFile1Word() != null) {
                    writer.printf("      Слово %d: удалено \"%s\"%n",
                        wordDiff.getPosition() + 1, wordDiff.getFile1Word());
                } else if (wordDiff.getFile1Word() != null && wordDiff.getFile2Word() != null &&
                    !wordDiff.getFile1Word().equals(wordDiff.getFile2Word())) {
                    writer.printf("      Слово %d: \"%s\" -> \"%s\"%n",
                        wordDiff.getPosition() + 1, wordDiff.getFile1Word(), wordDiff.getFile2Word());
                }
            }
        }
    }

    private String getTypeDescription(DifferenceType type) {
        switch (type) {
            case IDENTICAL: return "Идентичны";
            case ADDED: return "Добавлена строка";
            case REMOVED: return "Удалена строка";
            case MODIFIED: return "Изменена строка";
            default: return "Неизвестный тип";
        }
    }
}
