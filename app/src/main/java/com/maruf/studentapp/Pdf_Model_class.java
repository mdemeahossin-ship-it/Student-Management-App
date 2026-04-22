package com.maruf.studentapp;

public class Pdf_Model_class {

    String title;

    // PDF file URL
    String filePath;

    public Pdf_Model_class(String title, String filePath) {
        this.title = title;
        this.filePath = filePath;
    }

    public String getTitle() {
        return title;
    }

    public String getFilePath() {
        return filePath;
    }
}
