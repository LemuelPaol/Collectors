package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.EtichettaDiscografica;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.shape.SVGPath;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class EtichetteDiscograficheController implements Initializable, DataInitializable<EtichettaDiscografica> {
    @FXML
    private Button nuovaEtichettaButton;
    @FXML
    private TableView<EtichettaDiscografica> tabellaEtichette;
    @FXML
    private TableColumn<EtichettaDiscografica, String> nomeTableColumn;
    @FXML
    private TableColumn<EtichettaDiscografica, String> fondatoreTableColumn;
    @FXML
    private TableColumn<EtichettaDiscografica, String> annoFondazioneTableColumn;
    @FXML
    private TableColumn<EtichettaDiscografica, Button> visualizzaTableColumn;

    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public EtichetteDiscograficheController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        nomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        fondatoreTableColumn.setCellValueFactory(new PropertyValueFactory<>("fondatore"));
        annoFondazioneTableColumn.setCellValueFactory(new PropertyValueFactory<>("annoFondazione"));
        visualizzaTableColumn.setCellValueFactory((CellDataFeatures<EtichettaDiscografica, Button> param) -> {
			final Button visualizzaButton = new Button();
            visualizzaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M4 6a2 2 0 1 1 0 4 2 2 0 0 1 0-4m2.625.547a3 3 0 0 0-5.584.953H.5a.5.5 0 0 0 0 1h.541A3 3 0 0 0 7 8a1 1 0 0 1 2 0 3 3 0 0 0 5.959.5h.541a.5.5 0 0 0 0-1h-.541a3 3 0 0 0-5.584-.953A2 2 0 0 0 8 6c-.532 0-1.016.208-1.375.547M14 8a2 2 0 1 1-4 0 2 2 0 0 1 4 0");
            icon.setScaleX(1);
            icon.setScaleY(1);
            visualizzaButton.setGraphic(icon);

			visualizzaButton.setOnAction((ActionEvent event) -> {
				dispatcher.renderView("infoEtichetta", param.getValue());
			});
			return new SimpleObjectProperty<Button>(visualizzaButton);
		});

        try {
			List<EtichettaDiscografica> listaEtichette = implementation.findAllEtichette();
			ObservableList<EtichettaDiscografica> etichetteData = FXCollections.observableArrayList(listaEtichette);
			tabellaEtichette.setItems(etichetteData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void nuovaEtichettaAction(ActionEvent event) {
        EtichettaDiscografica etichettaDiscografica = new EtichettaDiscografica();
        dispatcher.renderView("addEtichetta", etichettaDiscografica);
    }
}