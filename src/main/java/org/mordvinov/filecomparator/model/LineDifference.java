package org.mordvinov.filecomparator;

import java.util.List;

public class LineDifference {
    private int lineNumber;
    private String lineFile1;
    private String lineFile2;
    private List<WordDifference> wordDifferences;
    private DifferenceType type;

    public LineDifference(int lineNumber, String lineFile1, String lineFile2, List<WordDifference> wordDifferences, DifferenceType type) {
        this.lineNumber = lineNumber;
        this.lineFile1 = lineFile1;
        this.lineFile2 = lineFile2;
        this.wordDifferences = wordDifferences;
        this.type = type;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    public String getLineFile1() {
        return lineFile1;
    }

    public void setLineFile1(String lineFile1) {
        this.lineFile1 = lineFile1;
    }

    public String getLineFile2() {
        return lineFile2;
    }

    public void setLineFile2(String lineFile2) {
        this.lineFile2 = lineFile2;
    }

    public List<WordDifference> getWordDifferences() {
        return wordDifferences;
    }

    public void setWordDifferences(List<WordDifference> wordDifferences) {
        this.wordDifferences = wordDifferences;
    }

    public DifferenceType getType() {
        return type;
    }

    public void setType(DifferenceType type) {
        this.type = type;
    }

    public String getDescription() {
        switch (type) {
            case IDENTICAL: return "Строки идентичны";
            case ADDED: return "Добавлена строка: " + lineFile1;
            case REMOVED: return "Удалена строка: " + lineFile2;
            case MODIFIED: return "Изменено: '" + lineFile1 + "' -> '" + lineFile2 + "'";
            default: return "Неизвестный тип различия";
        }
    }
}




