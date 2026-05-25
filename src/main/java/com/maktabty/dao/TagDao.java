package com.maktabty.dao;

import com.maktabty.database.DatabaseHelper;
import com.maktabty.model.Tag;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TagDao {
    public List<Tag> findAll() throws SQLException {
        List<Tag> tags = new ArrayList<>();
        try (Connection c = DatabaseHelper.getConnection(); PreparedStatement ps = c.prepareStatement("SELECT id,name FROM tags ORDER BY name")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) tags.add(new Tag(rs.getInt("id"), rs.getString("name")));
        }
        return tags;
    }

    public Tag insert(Tag tag) throws SQLException {
        try (Connection c = DatabaseHelper.getConnection(); PreparedStatement ps = c.prepareStatement("INSERT INTO tags(name) VALUES(?)", Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, tag.getName()); ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys(); if (rs.next()) tag.setId(rs.getInt(1));
        }
        return tag;
    }

    public void update(Tag tag) throws SQLException {
        try (Connection c = DatabaseHelper.getConnection(); PreparedStatement ps = c.prepareStatement("UPDATE tags SET name=? WHERE id=?")) {
            ps.setString(1, tag.getName()); ps.setInt(2, tag.getId()); ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = DatabaseHelper.getConnection(); PreparedStatement ps = c.prepareStatement("DELETE FROM tags WHERE id=?")) {
            ps.setInt(1, id); ps.executeUpdate();
        }
    }
}
