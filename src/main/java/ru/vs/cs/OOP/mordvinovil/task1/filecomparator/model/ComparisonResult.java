package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model;

import java.util.List;

public class ComparisonResult {
    private final boolean identical;
    private int totalLinesFile1;
    private int totalLinesFile2;
    private List<LineDifference> lineDifference;

    public ComparisonResult(boolean identical, int totalLinesFile1, int totalLinesFile2, List<LineDifference> lineDifference) {
        this.identical = identical;
        this.totalLinesFile1 = totalLinesFile1;
        this.totalLinesFile2 = totalLinesFile2;
        this.lineDifference = lineDifference;
    }

    public ComparisonResult(boolean identical) {
        this.identical = identical;
    }

    public boolean isIdentical() {
        return identical;
    }

    public int getTotalLinesFile1() {
        return totalLinesFile1;
    }


    public int getTotalLinesFile2() {
        return totalLinesFile2;
    }

    public List<LineDifference> getLineDifference() {
        return lineDifference;
    }

    @Override
    public String toString() {
        return "ComparisonResult{" +
            "identical=" + identical +
            ", totalLinesFile1=" + totalLinesFile1 +
            ", totalLinesFile2=" + totalLinesFile2 +
            ", lineDifference=" + lineDifference +
            '}';
    }
}
