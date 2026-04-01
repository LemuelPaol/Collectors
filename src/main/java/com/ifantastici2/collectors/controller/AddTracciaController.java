package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.time.DateTimeException;
import java.time.LocalTime;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Traccia;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddTracciaController implements Initializable, DataInitializable<Traccia> {
    @FXML
    private Label avvisoLabel;
    @FXML
    private TextArea testoField;
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private TextField isrcField;
    @FXML
    private TextField titoloField;
    @FXML
    private TextField oraField;
    @FXML
    private TextField minutiField;
    @FXML
    private TextField secondiField;

    private Traccia traccia;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddTracciaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        confermaButton.disableProperty().bind(isrcField.textProperty().isEmpty()
                                        .or(titoloField.textProperty().isEmpty()
                                        .or(oraField.textProperty().isEmpty()
                                        .or(minutiField.textProperty().isEmpty()
                                        .or(secondiField.textProperty().isEmpty())))));
    }

    @Override
    public void initializeData(Traccia traccia) {
        this.traccia = traccia;
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("infoDiscoMusicista", traccia.getDisco());
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            traccia.setISRC(isrcField.getText());
            traccia.setTitolo(titoloField.getText());
            traccia.setDurata(LocalTime.of(Integer.parseInt(oraField.getText()), Integer.parseInt(minutiField.getText()), Integer.parseInt(secondiField.getText())));
            if (testoField.getText().length() != 0) traccia.setTesto(testoField.getText());

            implementation.aggiungiTraccia(traccia);
            dispatcher.renderView("infoDiscoMusicista", traccia.getDisco());
        } catch (NumberFormatException e) {
            avvisoLabel.setText("È stato digitato un carattere non valido.");
            avvisoLabel.setVisible(true);
        } catch (DateTimeException e) {
            avvisoLabel.setText("È stata digitata una durata non valida.");
            avvisoLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}