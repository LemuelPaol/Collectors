package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.domain.Coppia;
import com.ifantastici2.collectors.domain.Disco;
import com.ifantastici2.collectors.domain.Stato;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddDiscoCollezioneController implements Initializable, DataInitializable<Coppia<Collezionista, Disco>> {
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private ImageView copertinaDisco;
    @FXML
    private Label titoloDiscoLabel;
    @FXML
    private Label nomeArteLabel;
    @FXML
    private Label formatoLabel;
    @FXML
    private ComboBox<Stato> statoBox;
    @FXML
    private ComboBox<Collezione> collezioniBox;

    private Collezionista collezionista;
    private Disco disco;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddDiscoCollezioneController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        statoBox.getItems().addAll(Stato.values());
        confermaButton.disableProperty().bind(statoBox.valueProperty().isNull().or(collezioniBox.valueProperty().isNull()));
    }
    
    @Override
    public void initializeData(Coppia<Collezionista, Disco> coppia) {
        this.collezionista = coppia.getPrimo();
        this.disco = coppia.getSecondo();

        this.titoloDiscoLabel.setText(disco.getTitolo());
        this.nomeArteLabel.setText(disco.getMusicista().getInfo().getNomeArte());
        this.formatoLabel.setText(String.valueOf(disco.getFormato()));

        try {
            this.copertinaDisco.setImage(new Image(implementation.findCopertinaByDisco(disco)));
            collezioniBox.getItems().addAll(implementation.findCollezioniByCollezionista(collezionista));
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("scopri", collezionista);
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            implementation.aggiungiDiscoCollezione(collezioniBox.getValue(), disco, statoBox.getValue());
            dispatcher.renderView("scopri", collezionista);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}