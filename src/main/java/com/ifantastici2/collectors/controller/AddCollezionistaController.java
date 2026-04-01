package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddCollezionistaController implements Initializable, DataInitializable<Collezionista> {
    @FXML
    private Label avvisoLabel;
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private TextField nicknameField;
    @FXML
    private TextField emailField;

    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddCollezionistaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        confermaButton.disableProperty().bind(nicknameField.textProperty().isEmpty().or(emailField.textProperty().isEmpty()));
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("collezionisti", null);
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            implementation.registrazione(nicknameField.getText(), emailField.getText());
            dispatcher.renderView("collezionisti", null);
        } catch (ApplicationException e) {
            avvisoLabel.setVisible(true);
            System.err.println(e.getMessage());
        }
    }
}