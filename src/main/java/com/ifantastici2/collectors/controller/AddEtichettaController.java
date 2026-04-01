package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.EtichettaDiscografica;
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

public class AddEtichettaController implements Initializable, DataInitializable<EtichettaDiscografica> {
    @FXML
    private Label avvisoLabel;
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private TextField partitaIVAField;
    @FXML
    private TextField nomeField;
    @FXML
    private TextField fondatoreField;
    @FXML
    private TextField annoFondazioneField;
    @FXML
    private TextField annoChiusuraField;

    private EtichettaDiscografica etichettaDiscografica;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddEtichettaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        confermaButton.disableProperty().bind(partitaIVAField.textProperty().isEmpty()
                .or(nomeField.textProperty().isEmpty()
                .or(fondatoreField.textProperty().isEmpty()
                .or(annoFondazioneField.textProperty().isEmpty()))));
    }

    @Override
    public void initializeData(EtichettaDiscografica etichettaDiscografica) {
        this.etichettaDiscografica = etichettaDiscografica;
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("etichette", null);
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            etichettaDiscografica.setpIVA(Long.parseLong(partitaIVAField.getText()));
            etichettaDiscografica.setNome(nomeField.getText());
            etichettaDiscografica.setFondatore(fondatoreField.getText());
            etichettaDiscografica.setAnnoFondazione(Integer.parseInt(annoFondazioneField.getText()));
            if (annoChiusuraField.getText().length() != 0) etichettaDiscografica.setAnnoChiusura(Integer.parseInt(annoChiusuraField.getText()));

            implementation.aggiungiEtichetta(etichettaDiscografica);
            dispatcher.renderView("etichette", null);
        } catch (NumberFormatException e) {
            avvisoLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}