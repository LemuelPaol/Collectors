package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Disco;
import com.ifantastici2.collectors.domain.Traccia;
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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class InfoDiscoMusicistaController implements Initializable, DataInitializable<Disco> {
    @FXML
    private ImageView copertinaDisco;
    @FXML
    private Button indietroButton;
    @FXML
    private Button nuovaTracciaButton;
    @FXML
    private Label titoloDiscoLabel;
    @FXML
    private Label annoLabel;
    @FXML
    private Label formatoLabel;
    @FXML
    private Label genereLabel;
    @FXML
    private Label barcodeLabel;
    @FXML
    private TableView<Traccia> tabellaTracce;
    @FXML
    private TableColumn<Traccia, String> isrcTableColumn;
    @FXML
    private TableColumn<Traccia, String> titoloTableColumn;
    @FXML
    private TableColumn<Traccia, String> durataTableColumn;

    private Disco disco;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public InfoDiscoMusicistaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        isrcTableColumn.setCellValueFactory(new PropertyValueFactory<>("ISRC"));
        titoloTableColumn.setCellValueFactory(new PropertyValueFactory<>("titolo"));
        durataTableColumn.setCellValueFactory(new PropertyValueFactory<>("durata"));
    }
    
    @Override
    public void initializeData(Disco disco) {
        this.disco = disco;

        this.titoloDiscoLabel.setText(disco.getTitolo());
        this.annoLabel.setText(String.valueOf(disco.getAnno()));
        this.formatoLabel.setText(String.valueOf(disco.getFormato()));
        this.genereLabel.setText(disco.getGenere().getNome());
        if (disco.getBarcode() != null) {
            this.barcodeLabel.setText(disco.getBarcode());
        } else {
            this.barcodeLabel.setText("Non disponibile");
        }

        try {
            this.copertinaDisco.setImage(new Image(implementation.findCopertinaByDisco(disco)));

			List<Traccia> listaTracce = implementation.elencoTracceByDisco(disco);
			ObservableList<Traccia> tracceData = FXCollections.observableArrayList(listaTracce);
			tabellaTracce.setItems(tracceData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("infoMusicista", disco.getMusicista());
    }

    @FXML
    public void nuovaTracciaAction(ActionEvent event) {
        Traccia traccia = new Traccia();
        traccia.setDisco(disco);
        dispatcher.renderView("addTraccia", traccia);
    }
}