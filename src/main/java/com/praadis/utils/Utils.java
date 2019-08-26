/**
 * 
 */
package com.praadis.utils;

import java.util.Optional;

import com.praadis.bean.User;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;

/**
 * @author shameem
 *
 */
public class Utils {

    public static Optional<ButtonType> result;
    public static User user ;
    
    
    public static void alertBox(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Information Dialog");
        alert.setHeaderText(null);
        alert.setContentText(message);
        result = alert.showAndWait();
    }
    
}
