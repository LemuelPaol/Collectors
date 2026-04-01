package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddCondivisioneController implements Initializable, DataInitializable<Collezione> {
    @FXML
    private ComboBox<Collezionista> collezionistiBox;
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;

    private Collezione collezione;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddCondivisioneController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            collezionistiBox.getItems().addAll(implementation.findAllCollezionisti());
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }

        confermaButton.disableProperty().bind(collezionistiBox.valueProperty().isNull());
    }
    
    @Override
    public void initializeData(Collezione collezione) {
        this.collezione = collezione;
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("listaCollezionistiCondivisioni", collezione);
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            implementation.aggiungiCondivisioneCollezione(collezionistiBox.getValue(), collezione);
            dispatcher.renderView("listaCollezionistiCondivisioni", collezione);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}