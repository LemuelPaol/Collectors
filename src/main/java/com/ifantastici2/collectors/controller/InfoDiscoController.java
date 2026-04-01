package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Coppia;
import com.ifantastici2.collectors.domain.Disco;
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

public class InfoDiscoController implements Initializable, DataInitializable<Coppia<Collezione, Disco>> {
    @FXML
    private Button indietroButton;
    @FXML
    private Label titoloDisco;
    @FXML
    private Label musicistaLabel;
    @FXML
    private Label annoLabel;
    @FXML
    private Label formatoLabel;
    @FXML
    private Label genereLabel;
    @FXML
    private Label barcodeLabel;

    private Collezione collezione;
    private Disco disco;
    private ViewDispatcher dispatcher;


    public InfoDiscoController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {}
    
    @Override
    public void initializeData(Coppia<Collezione, Disco> coppia) {
        this.collezione = coppia.getPrimo();
        this.disco = coppia.getSecondo();

        this.titoloDisco.setText(disco.getTitolo());
        this.musicistaLabel.setText(disco.getMusicista().getInfo().getNomeArte());
        this.annoLabel.setText(String.valueOf(disco.getAnno()));
        this.formatoLabel.setText(String.valueOf(disco.getFormato()));
        this.genereLabel.setText(disco.getGenere().getNome());

        if (disco.getBarcode() != null) {
            this.barcodeLabel.setText(disco.getBarcode());
        } else {
            this.barcodeLabel.setText("Non disponibile");
        }
        
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("infoCollezione", collezione);
    }
}