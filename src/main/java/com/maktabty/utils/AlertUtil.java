package com.maktabty.utils;

import javafx.scene.control.Alert;

public class AlertUtil {
    public static void info(String t, String m){Alert a=new Alert(Alert.AlertType.INFORMATION);a.setTitle(t);a.setHeaderText(null);a.setContentText(m);a.showAndWait();}
    public static void error(String t, String m){Alert a=new Alert(Alert.AlertType.ERROR);a.setTitle(t);a.setHeaderText(null);a.setContentText(m);a.showAndWait();}
}
