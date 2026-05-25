package com.maktabty.dao;

import com.maktabty.database.DatabaseHelper;
import com.maktabty.model.Book;
import com.maktabty.model.Tag;

import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;

public class BookDao {
    public List<Book> findAll() throws SQLException {
        Map<Integer, Book> map = new LinkedHashMap<>();
        String sql = "SELECT b.id,b.title,b.total_pages,b.pages_read,t.id as tag_id,t.name as tag_name FROM books b LEFT JOIN book_tags bt ON b.id=bt.book_id LEFT JOIN tags t ON bt.tag_id=t.id ORDER BY b.id DESC";
        try (Connection c = DatabaseHelper.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                Book b = map.computeIfAbsent(id, k -> new Book(id, rs.getString("title"), rs.getInt("total_pages"), rs.getInt("pages_read")));
                int tagId = rs.getInt("tag_id");
                if (!rs.wasNull()) b.getTags().add(new Tag(tagId, rs.getString("tag_name")));
            }
        }
        return new ArrayList<>(map.values());
    }

    public Book insert(Book b) throws SQLException {
        try (Connection c = DatabaseHelper.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO books(title,total_pages,pages_read) VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, b.getTitle()); ps.setInt(2, b.getTotalPages()); ps.setInt(3, b.getPagesRead()); ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys(); if (rs.next()) b.setId(rs.getInt(1));
            }
            linkTags(c, b);
            c.commit();
        }
        return b;
    }

    public void update(Book b) throws SQLException {
        try (Connection c = DatabaseHelper.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement("UPDATE books SET title=?, total_pages=?, pages_read=? WHERE id=?")) {
                ps.setString(1, b.getTitle()); ps.setInt(2, b.getTotalPages()); ps.setInt(3, b.getPagesRead()); ps.setInt(4, b.getId()); ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM book_tags WHERE book_id=?")) { ps.setInt(1, b.getId()); ps.executeUpdate(); }
            linkTags(c, b); c.commit();
        }
    }

    private void linkTags(Connection c, Book b) throws SQLException {
        String sql = "INSERT OR IGNORE INTO book_tags(book_id,tag_id) VALUES(?,?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            for (Tag t : b.getTags()) { ps.setInt(1, b.getId()); ps.setInt(2, t.getId()); ps.addBatch(); }
            ps.executeBatch();
        }
    }
    public void delete(int id) throws SQLException { try (Connection c=DatabaseHelper.getConnection(); PreparedStatement ps=c.prepareStatement("DELETE FROM books WHERE id=?")){ps.setInt(1,id);ps.executeUpdate();}}
    public List<Book> search(String q) throws SQLException { return findAll().stream().filter(b->b.getTitle().toLowerCase().contains(q.toLowerCase())).collect(Collectors.toList()); }
}
