package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model;

import ru.vs.cs.OOP.mordvinovil.task1.filecomparator.enums.DifferenceType;

import java.util.List;

public class LineDifference {
    private final int lineNumber;
    private final String lineFile1;
    private final String lineFile2;
    private final List<WordDifference> wordDifferences;
    private final DifferenceType type;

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

    public String getLineFile1() {
        return lineFile1;
    }

    public String getLineFile2() {
        return lineFile2;
    }

    public List<WordDifference> getWordDifferences() {
        return wordDifferences;
    }

    public DifferenceType getType() {
        return type;
    }
}




