package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ListaCollezionistiCondivisioniController implements Initializable, DataInitializable<Collezione> {
    @FXML
    private Button indietroButton;
    @FXML
    private Button nuovaCondivisioneButton;
    @FXML
    private TableView<Collezionista> tabellaCollezionisti;
    @FXML
    private TableColumn<Collezionista, String> nicknameTableColumn;
    @FXML
    private TableColumn<Collezionista, String> emailTableColumn;

    private Collezione collezione;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public ListaCollezionistiCondivisioniController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaCollezionisti.setPlaceholder(new Label("Non stai condividendo questa collezione con nessuno"));

        nicknameTableColumn.setCellValueFactory(new PropertyValueFactory<>("nickname"));
        emailTableColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
    }

    @Override
    public void initializeData(Collezione collezione) {
        this.collezione = collezione;

        try {
			List<Collezionista> listaCollezionisti = implementation.findCollezionistiByCollezioneCondivisa(collezione);
			ObservableList<Collezionista> collezionistiData = FXCollections.observableArrayList(listaCollezionisti);
			tabellaCollezionisti.setItems(collezionistiData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("infoCollezione", collezione);
    }

    @FXML
    public void nuovaCondivisioneAction(ActionEvent event) {
        dispatcher.renderView("addCondivisione", collezione);
    }
}