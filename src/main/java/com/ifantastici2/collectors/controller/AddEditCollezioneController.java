package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Visibilita;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddEditCollezioneController implements Initializable, DataInitializable<Collezione> {
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private Label nomeVista;
    @FXML
    private TextField nomeField;
    @FXML
    private ComboBox<Visibilita> visibilitaBox;
    
    private Collezione collezione;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddEditCollezioneController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        visibilitaBox.getItems().addAll(Visibilita.values());
        confermaButton.disableProperty().bind(visibilitaBox.valueProperty().isNull().or(nomeField.textProperty().isEmpty()));
    }

    @Override
    public void initializeData(Collezione collezione) {
        this.collezione = collezione;

        this.nomeField.setText(collezione.getNome());
        this.visibilitaBox.setValue(collezione.getVisibilita());

        if (collezione.getId() != null) {
            nomeVista.setText("Modifica collezione");
            nomeField.setVisible(false);
        }
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("collezioni", collezione.getCollezionista());
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            collezione.setNome(nomeField.getText());
            collezione.setVisibilita(visibilitaBox.getValue());
            
            if (collezione.getId() == null) {
                implementation.aggiungiCollezione(collezione);
            } else {
                implementation.modificaCollezione(collezione);
            }
            
            dispatcher.renderView("collezioni", collezione.getCollezionista());
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}