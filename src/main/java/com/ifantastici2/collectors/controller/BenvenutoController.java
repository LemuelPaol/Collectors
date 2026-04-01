package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class BenvenutoController implements Initializable, DataInitializable<Object> {
    @FXML
    private Button accediButton;
    @FXML
    private Button registratiButton;

    private ViewDispatcher dispatcher;

    public BenvenutoController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {}

    @FXML
    public void accediAction(ActionEvent event) {
        dispatcher.accedi();
    }

    @FXML
    public void registratiAction(ActionEvent event) {
        dispatcher.registrati();
    }
}