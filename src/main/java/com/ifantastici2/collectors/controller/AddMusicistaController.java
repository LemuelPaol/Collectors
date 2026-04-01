package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.InfoMusicista;
import com.ifantastici2.collectors.domain.Musicista;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddMusicistaController implements Initializable, DataInitializable<Musicista> {
    @FXML
    private Label avvisoLabel;
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private TextField pIVAField;
    @FXML
    private TextField nomeField;
    @FXML
    private TextField cognomeField;
    @FXML
    private TextField luogoNascitaField;
    @FXML
    private TextField nomeArteField;
    @FXML
    private TextField numeroPartitureField;
    @FXML
    private TextArea biografiaField;
    @FXML
    private DatePicker dataNascitaPicker;
    @FXML
    private CheckBox cantanteBox;
    @FXML
    private CheckBox compositoreBox;
    @FXML
    private CheckBox strumentistaBox;

    private Musicista musicista;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddMusicistaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        compositoreBox.selectedProperty().addListener(new ChangeListener<Boolean>() {
            @Override
            public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
                if (newValue) {
                    numeroPartitureField.setVisible(true);
        
                    confermaButton.disableProperty().bind(pIVAField.textProperty().isEmpty().or(nomeField.textProperty().isEmpty()
                                                                                            .or(cognomeField.textProperty().isEmpty()
                                                                                            .or(dataNascitaPicker.valueProperty().isNull()
                                                                                            .or(luogoNascitaField.textProperty().isEmpty()
                                                                                            .or(nomeArteField.textProperty().isEmpty()
                                                                                            .or(biografiaField.textProperty().isEmpty()
                                                                                            .or(numeroPartitureField.textProperty().isEmpty()))))))));
                } else {
                    numeroPartitureField.setVisible(false);
                    numeroPartitureField.setText("");
                    confermaButton.disableProperty().bind(pIVAField.textProperty().isEmpty().or(nomeField.textProperty().isEmpty()
                                                                                            .or(cognomeField.textProperty().isEmpty()
                                                                                            .or(dataNascitaPicker.valueProperty().isNull()
                                                                                            .or(luogoNascitaField.textProperty().isEmpty()
                                                                                            .or(nomeArteField.textProperty().isEmpty()
                                                                                            .or(biografiaField.textProperty().isEmpty())))))));
                }
            }
        });

        confermaButton.disableProperty().bind(pIVAField.textProperty().isEmpty().or(nomeField.textProperty().isEmpty()
                                                                                            .or(cognomeField.textProperty().isEmpty()
                                                                                            .or(dataNascitaPicker.valueProperty().isNull()
                                                                                            .or(luogoNascitaField.textProperty().isEmpty()
                                                                                            .or(nomeArteField.textProperty().isEmpty()
                                                                                            .or(biografiaField.textProperty().isEmpty())))))));
    }

    @Override
    public void initializeData(Musicista musicista) {
        this.musicista = musicista;
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("musicisti", null);
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            musicista.setpIVA(Long.parseLong(pIVAField.getText()));
            musicista.setNome(nomeField.getText());
            musicista.setCognome(cognomeField.getText());
            musicista.setDataNascita(dataNascitaPicker.getValue());
            musicista.setLuogoNascita(luogoNascitaField.getText());

            Set<String> tipo = new HashSet<>();
            if (cantanteBox.isSelected()) tipo.add("Cantante");
            if (compositoreBox.isSelected()) tipo.add("Compositore");
            if (strumentistaBox.isSelected()) tipo.add("Strumentista");
            musicista.setTipo(tipo);

            InfoMusicista infoMusicista = new InfoMusicista();
            infoMusicista.setNomeArte(nomeArteField.getText());
            infoMusicista.setBiografia(biografiaField.getText());
            if (compositoreBox.isSelected()) infoMusicista.setPartiture(Integer.parseInt(numeroPartitureField.getText()));
            musicista.setInfo(infoMusicista);

            implementation.aggiungiMusicista(musicista);
            dispatcher.renderView("musicisti", null);
        } catch(NumberFormatException e) {
            avvisoLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}