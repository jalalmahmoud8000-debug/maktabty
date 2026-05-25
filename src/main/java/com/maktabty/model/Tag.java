package com.maktabty.model;

public class Tag {
    private int id;
    private String name;

    public Tag() {}
    public Tag(int id, String name) { this.id = id; this.name = name; }
    public Tag(String name) { this(0, name); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Tag name required");
        this.name = name;
    }

    @Override
    public String toString() { return name; }
}
