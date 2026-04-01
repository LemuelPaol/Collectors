package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RegistratiController implements Initializable, DataInitializable<Object> {
    @FXML
    private Label avvisoLabel;
    @FXML
    private Button indietroButton;
    @FXML
    private Button accediButton;
    @FXML
    private Button registratiButton;
    @FXML
    private TextField nicknameField;
    @FXML
    private TextField emailField;

    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;

    public RegistratiController() {
        dispatcher = ViewDispatcher.getInstance();
    }
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        registratiButton.disableProperty().bind(nicknameField.textProperty().isEmpty().or(emailField.textProperty().isEmpty()));
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.esci();
    }

    @FXML
    public void accediAction(ActionEvent event) {
        dispatcher.accedi();
    }

    @FXML
    public void registratiAction(ActionEvent event) {
        try {
            implementation.registrazione(nicknameField.getText(), emailField.getText());

            avvisoLabel.setVisible(true);
            avvisoLabel.setText("Registrazione andata a buon fine.");
            avvisoLabel.setTextFill(Color.GREEN);
        } catch (ApplicationException e) {
            avvisoLabel.setVisible(true);
            avvisoLabel.setText("Registrazione non andata a buon fine.");
            avvisoLabel.setTextFill(Color.RED);

            System.err.println(e.getMessage());
        }
    }
}