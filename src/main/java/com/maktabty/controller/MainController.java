package com.maktabty.controller;

import com.maktabty.dao.BookDao;
import com.maktabty.model.Book;
import com.maktabty.utils.AlertUtil;
import com.maktabty.utils.CsvUtil;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.Comparator;
import java.util.stream.Collectors;

public class MainController {
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleCol;
    @FXML private TableColumn<Book, String> totalCol;
    @FXML private TableColumn<Book, String> readCol;
    @FXML private TableColumn<Book, String> progressCol;
    @FXML private TableColumn<Book, String> tagsCol;
    @FXML private TextField searchField;

    private final ObservableList<Book> books = FXCollections.observableArrayList();
    private final BookDao dao = new BookDao();

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitle()));
        totalCol.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getTotalPages())));
        readCol.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getPagesRead())));
        progressCol.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.1f%%", c.getValue().getReadingPercentage())));
        tagsCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTags().stream().map(t -> t.getName()).collect(Collectors.joining(", "))));
        refresh();
    }

    @FXML public void refresh() { try { books.setAll(dao.findAll().stream().sorted(Comparator.comparingDouble(Book::getReadingPercentage).reversed()).toList()); bookTable.setItems(books);} catch (Exception e){ AlertUtil.error("Error", e.getMessage()); }}
    @FXML public void search() { String q=searchField.getText(); if(q==null||q.isBlank()) refresh(); else bookTable.setItems(books.filtered(b->b.getTitle().toLowerCase().contains(q.toLowerCase()))); }
    @FXML public void addBook(){ AlertUtil.info("Info","Use edit dialog implementation extension point."); }
    @FXML public void editBook(){ AlertUtil.info("Info","Use edit dialog implementation extension point."); }
    @FXML public void deleteBook(){ Book b=bookTable.getSelectionModel().getSelectedItem(); if(b==null) return; try{dao.delete(b.getId()); refresh(); AlertUtil.info("Deleted","Book deleted");}catch(Exception e){AlertUtil.error("Error",e.getMessage());}}
    @FXML public void manageTags(){ AlertUtil.info("Tags","Tag manager can be added as separate FXML dialog."); }
    @FXML public void exportCsv(){ try{ FileChooser ch=new FileChooser(); ch.setInitialFileName("books.csv"); File f=ch.showSaveDialog(bookTable.getScene().getWindow()); if(f!=null){ CsvUtil.exportBooks(books, f); AlertUtil.info("Success","Exported CSV"); }}catch(Exception e){ AlertUtil.error("Error",e.getMessage()); }}
}
