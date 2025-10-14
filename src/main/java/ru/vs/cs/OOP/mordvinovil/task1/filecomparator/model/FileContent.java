package ru.vs.cs.OOP.mordvinovil.task1.filecomparator.model;

import java.util.ArrayList;
import java.util.List;

public class FileContent {
    private final String filePath;
    private final List<String> textContent;

    public FileContent(String filePath) {
        this.filePath = filePath;
        this.textContent = new ArrayList<>();
    }

    public void addTextContent(String text) {
        if (text != null) {
            this.textContent.add(text);
        }
    }

    @Override
    public String toString() {
        return "FileContent{" +
            "filePath='" + filePath + '\'' +
            ", textContent=" + textContent +
            '}';
    }

    public List<String> getTextContent() {
        return textContent;
    }
}

