package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.PersonaNotFoundException;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Persona;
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

public class AccediController implements Initializable, DataInitializable<Object> {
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
    @FXML
    private Label avvisoLabel;

    private ViewDispatcher dispatcher;
    private Query_JDBC implementation = BusinessFactory.getImplementation();

    public AccediController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {}

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.esci();
    }

    @FXML
    public void accediAction(ActionEvent event) {
        try {
			Persona persona = implementation.login(nicknameField.getText(), emailField.getText());
			dispatcher.accessoEffettuato(persona);
		} catch (PersonaNotFoundException e) {
			avvisoLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    public void registratiAction(ActionEvent event) {
        dispatcher.registrati();
    }
}