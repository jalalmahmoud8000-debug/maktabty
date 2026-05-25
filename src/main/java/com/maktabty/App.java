package com.maktabty;

import com.maktabty.database.DatabaseHelper;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        DatabaseHelper.initializeDatabase();
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/maktabty/view/MainView.fxml"));
        Scene scene = new Scene(loader.load(), 1100, 700);
        scene.getStylesheets().add(App.class.getResource("/com/maktabty/css/style.css").toExternalForm());
        stage.setTitle("Maktabty - Personal Library Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
