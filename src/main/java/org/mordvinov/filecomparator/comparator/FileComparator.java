package org.mordvinov.filecomparator.comparator;

import org.mordvinov.filecomparator.model.ComparisonResult;
import org.mordvinov.filecomparator.enums.DifferenceType;
import org.mordvinov.filecomparator.model.LineDifference;
import org.mordvinov.filecomparator.model.WordDifference;
import org.mordvinov.filecomparator.model.FileContent;

import java.util.ArrayList;
import java.util.List;

public class LineComparator {
    public ComparisonResult lineCompare(FileContent file1, FileContent file2) {
        List<LineDifference> lineDifferences = new ArrayList<>();
        ComparisonResult checkIsIdentical = checkIsIdentical(file1, file2);

        List<String> linesFile1 = file1.getTextContent();
        List<String> linesFile2 = file2.getTextContent();

        int maxLength = Math.max(linesFile1.size(), linesFile2.size());

        for (int i = 0; i < maxLength; i++) {
            String line1 = i < linesFile1.size() ? linesFile1.get(i) : null;
            String line2 = i < linesFile2.size() ? linesFile2.get(i) : null;

            String[] words1 = (line1 != null) ? line1.split("\\s+") : new String[0];
            String[] words2 = (line2 != null) ? line2.split("\\s+") : new String[0];

            LineDifference lineDifference = new LineDifference(i, line1, line2,
                findWordDifferences(words1, words2), determineType(line1, line2));
            lineDifferences.add(lineDifference);
        }
        int totalLinesFile1 = linesFile1.size();
        int totalLinesFile2 = linesFile2.size();

        if (checkIsIdentical.isIdentical()) {
            return new ComparisonResult(true, totalLinesFile1, totalLinesFile2,
                new ArrayList<>());
        }

        return new ComparisonResult(false, totalLinesFile1, totalLinesFile2, lineDifferences);
    }

    public ComparisonResult checkIsIdentical(FileContent file1, FileContent file2) {
        if (file1 == null || file2 == null) return new ComparisonResult(false);

        List<String> content1 = file1.getTextContent();
        List<String> content2 = file2.getTextContent();

        if (content1.size() != content2.size()) return new ComparisonResult(false);

        for (int i = 0; i < content1.size(); i++) {
            if (!content1.get(i).equals(content2.get(i))) {
                return new ComparisonResult(false);
            }
        }
        return new ComparisonResult(true);
    }

    public DifferenceType determineType(String line1, String line2) {
        if (line1 == null && line2 == null) return DifferenceType.IDENTICAL;
        if (line1 == null) return DifferenceType.ADDED;
        if (line2 == null) return DifferenceType.REMOVED;
        if (line1.equals(line2)) return DifferenceType.IDENTICAL;
        return DifferenceType.MODIFIED;
    }

    private  List<WordDifference> findWordDifferences(String[] words1, String[] words2) {
        List<WordDifference> wordDifferences = new ArrayList<>();

        int maxLength = Math.max(words1.length, words2.length);

        for (int i = 0; i < maxLength; i++) {
            String word1 = i < words1.length ? words1[i] : null;
            String word2 = i < words2.length ? words2[i] : null;

            wordDifferences.add(new WordDifference(i, word1, word2));
        }
        return wordDifferences;
    }
}
