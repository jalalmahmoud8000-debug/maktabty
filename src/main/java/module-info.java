module com.maktabty {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.maktabty to javafx.fxml;
    opens com.maktabty.controller to javafx.fxml;
    exports com.maktabty;
}
