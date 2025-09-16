package org.mordvinov.filecomparator;

public class WordDifference {
        private int position;
        private String file1Word;
        private String file2Word;

    public WordDifference(int position, String file1Word, String file2Word) {
        this.position = position;
        this.file1Word = file1Word;
        this.file2Word = file2Word;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getFile1Word() {
        return file1Word;
    }

    public void setFile1Word(String file1Word) {
        this.file1Word = file1Word;
    }

    public String getFile2Word() {
        return file2Word;
    }

    public void setFile2Word(String file2Word) {
        this.file2Word = file2Word;
    }
}

