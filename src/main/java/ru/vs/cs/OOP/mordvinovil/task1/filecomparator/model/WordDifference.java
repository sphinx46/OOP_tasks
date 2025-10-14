package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model;

public class WordDifference {
        private final int position;
        private final String file1Word;
        private final String file2Word;

    public WordDifference(int position, String file1Word, String file2Word) {
        this.position = position;
        this.file1Word = file1Word;
        this.file2Word = file2Word;
    }

    public int getPosition() {
        return position;
    }


    public String getFile1Word() {
        return file1Word;
    }


    public String getFile2Word() {
        return file2Word;
    }

}

