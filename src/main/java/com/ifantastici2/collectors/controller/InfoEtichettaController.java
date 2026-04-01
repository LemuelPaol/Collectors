package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.domain.EtichettaDiscografica;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class InfoEtichettaController implements Initializable, DataInitializable<EtichettaDiscografica> {
    @FXML
    private Button indietroButton;
    @FXML
    private Label partitaIVALabel;
    @FXML
    private Label nomeLabel;
    @FXML
    private Label fondatoreLabel;
    @FXML
    private Label annoFondazioneLabel;
    @FXML
    private Label annoChiusuraLabel;

    private ViewDispatcher dispatcher;


    public InfoEtichettaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {}
    
    @Override
    public void initializeData(EtichettaDiscografica etichettaDiscografica) {
        this.partitaIVALabel.setText(String.valueOf(etichettaDiscografica.getpIVA()));
        this.nomeLabel.setText(etichettaDiscografica.getNome());
        this.fondatoreLabel.setText(etichettaDiscografica.getFondatore());
        this.annoFondazioneLabel.setText(String.valueOf(etichettaDiscografica.getAnnoFondazione()));
        
        if (etichettaDiscografica.getAnnoChiusura() == 0) {
            this.annoChiusuraLabel.setText("-");
        }
        else {
            this.annoChiusuraLabel.setText(String.valueOf(etichettaDiscografica.getAnnoChiusura()));
        }
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("etichette", null);
    }
}