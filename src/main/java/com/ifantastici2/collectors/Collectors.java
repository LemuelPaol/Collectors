package com.ifantastici2.collectors;

import com.ifantastici2.collectors.view.ViewDispatcher;
import com.ifantastici2.collectors.view.ViewException;
import javafx.application.Application;
import javafx.stage.Stage;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class Collectors extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) {
        try {
            ViewDispatcher viewDispatcher = ViewDispatcher.getInstance();
            viewDispatcher.benvenuto(stage);
        } catch (ViewException e) {
            e.printStackTrace();
        }
    }
}