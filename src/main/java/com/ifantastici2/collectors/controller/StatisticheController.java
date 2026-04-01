package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Musicista;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class StatisticheController implements Initializable, DataInitializable<Object> {
    @FXML
    private Button cercaNumeroTracceButton;
    @FXML
    private Button cercaMinutiTotaliButton;
    @FXML
    private Button cercaNumeroCollezioniButton;
    @FXML
    private Button cercaNumeroDischiButton;
    @FXML
    private ComboBox<Musicista> musicista_numeroTracceBox;
    @FXML
    private ComboBox<Musicista> musicista_minutiTotaliBox;
    @FXML
    private ComboBox<String> collezionistaBox;
    @FXML
    private ComboBox<String> genereBox;
    @FXML
    private Label numeroTracceLabel;
    @FXML
    private Label minutiTotaliLabel;
    @FXML
    private Label numeroCollezioniLabel;
    @FXML
    private Label numeroDischiLabel;

    private Query_JDBC implementation = BusinessFactory.getImplementation();


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            musicista_numeroTracceBox.getItems().addAll(implementation.findAllMusicisti());
            musicista_minutiTotaliBox.getItems().addAll(implementation.findAllMusicisti());
            collezionistaBox.getItems().addAll(implementation.numeroCollezioniByCollezionista().keySet());
            genereBox.getItems().addAll(implementation.numeroDischiByGenere().keySet());

            cercaNumeroTracceButton.disableProperty().bind(musicista_numeroTracceBox.valueProperty().isNull());
            cercaMinutiTotaliButton.disableProperty().bind(musicista_minutiTotaliBox.valueProperty().isNull());
            cercaNumeroCollezioniButton.disableProperty().bind(collezionistaBox.valueProperty().isNull());
            cercaNumeroDischiButton.disableProperty().bind(genereBox.valueProperty().isNull());
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    public void cercaNumeroTracceAction(ActionEvent event) {
        try {
            numeroTracceLabel.setText(String.valueOf(implementation.numeroBraniByAutoreCollezioniPubbliche(musicista_numeroTracceBox.getValue())));
            numeroTracceLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    public void cercaMinutiTotaliAction(ActionEvent event) {
        try {
            minutiTotaliLabel.setText(String.valueOf(implementation.minutiTotaliBraniByAutoreCollezioniPubbliche(musicista_minutiTotaliBox.getValue())));
            minutiTotaliLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    public void cercaNumeroCollezioniAction(ActionEvent event) {
        try {
            for (Map.Entry<String, Integer> entry : implementation.numeroCollezioniByCollezionista().entrySet()) {
                if (collezionistaBox.getValue().equals(entry.getKey())) {
                    numeroCollezioniLabel.setText(String.valueOf(entry.getValue()));
                    numeroCollezioniLabel.setVisible(true);

                    break;
                }
            }
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }

    @FXML
    public void cercaNumeroDischiAction(ActionEvent event) {
        try {
            for (Map.Entry<String, Integer> entry : implementation.numeroDischiByGenere().entrySet()) {
                if (genereBox.getValue().equals(entry.getKey())) {
                    numeroDischiLabel.setText(String.valueOf(entry.getValue()));
                    numeroDischiLabel.setVisible(true);

                    break;
                }
            }
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}