package com.maktabty.model;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private int id;
    private String title;
    private int totalPages;
    private int pagesRead;
    private List<Tag> tags = new ArrayList<>();

    public Book() {}

    public Book(int id, String title, int totalPages, int pagesRead) {
        this.id = id;
        setTitle(title);
        setTotalPages(totalPages);
        setPagesRead(pagesRead);
    }

    public Book(String title, int totalPages, int pagesRead) {
        this(0, title, totalPages, pagesRead);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title required");
        this.title = title;
    }
    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) {
        if (totalPages <= 0) throw new IllegalArgumentException("Total pages must be > 0");
        if (pagesRead > totalPages) throw new IllegalArgumentException("Pages read cannot exceed total pages");
        this.totalPages = totalPages;
    }
    public int getPagesRead() { return pagesRead; }
    public void setPagesRead(int pagesRead) {
        if (pagesRead < 0) throw new IllegalArgumentException("Pages read cannot be negative");
        if (totalPages > 0 && pagesRead > totalPages) throw new IllegalArgumentException("Pages read cannot exceed total pages");
        this.pagesRead = pagesRead;
    }
    public List<Tag> getTags() { return tags; }
    public void setTags(List<Tag> tags) { this.tags = tags; }
    public double getReadingPercentage() {
        if (totalPages == 0) return 0;
        return (pagesRead * 100.0) / totalPages;
    }
}
