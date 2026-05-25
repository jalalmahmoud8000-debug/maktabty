package com.maktabty.utils;

import com.maktabty.model.Book;
import java.io.*;
import java.util.*;

public class CsvUtil {
    public static void exportBooks(List<Book> books, File file) throws IOException {
        try (PrintWriter w = new PrintWriter(new FileWriter(file))) {
            w.println("title,totalPages,pagesRead");
            for (Book b : books) w.printf("\"%s\",%d,%d%n", b.getTitle().replace("\"", ""), b.getTotalPages(), b.getPagesRead());
        }
    }
}
