package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.domain.Coppia;
import com.ifantastici2.collectors.domain.Disco;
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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.SVGPath;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ScopriController implements Initializable, DataInitializable<Collezionista> {
    @FXML
    private TableView<Disco> tabellaDischi;
    @FXML
    private TableColumn<Disco, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Disco, String> titoloTableColumn;
    @FXML
    private TableColumn<Disco, String> formatoTableColumn;
    @FXML
    private TableColumn<Disco, String> annoTableColumn;
    @FXML
    private TableColumn<Disco, Button> aggiungiTableColumn;

    private Collezionista collezionista;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;

    
    public ScopriController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        titoloTableColumn.setCellValueFactory(new PropertyValueFactory<>("titolo"));
        formatoTableColumn.setCellValueFactory(new PropertyValueFactory<>("formato"));
        annoTableColumn.setCellValueFactory(new PropertyValueFactory<>("anno"));
        immagineTableColumn.setCellValueFactory((CellDataFeatures<Disco, ImageView> param) -> {
            ImageView immagine = new ImageView();
            immagine.setFitWidth(50); immagine.setFitHeight(50); // Ri-dimensioniamo l'immagine.

            try {
                immagine.setImage(new Image(implementation.findCopertinaByDisco(param.getValue())));
            } catch (ApplicationException e) {
                System.err.println(e.getMessage());
            }

            return new SimpleObjectProperty<>(immagine);
        });
        aggiungiTableColumn.setCellValueFactory((CellDataFeatures<Disco, Button> param) -> {
			final Button aggiungiButton = new Button();
            aggiungiButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M8 4a.5.5 0 0 1 .5.5v3h3a.5.5 0 0 1 0 1h-3v3a.5.5 0 0 1-1 0v-3h-3a.5.5 0 0 1 0-1h3v-3A.5.5 0 0 1 8 4");
            icon.setScaleX(1);
            icon.setScaleY(1);
            aggiungiButton.setGraphic(icon);

			aggiungiButton.setOnAction((ActionEvent event) -> {
                Coppia<Collezionista, Disco> coppia = new Coppia<>();
                coppia.setPrimo(collezionista);
                coppia.setSecondo(param.getValue());
                dispatcher.renderView("addDiscoCollezione", coppia);
			});
			return new SimpleObjectProperty<Button>(aggiungiButton);
		});
    }

    @Override
    public void initializeData(Collezionista collezionista) {
        this.collezionista = collezionista;

        try {
			List<Disco> listaDischi = implementation.findAllDischi();
			ObservableList<Disco> dischiData = FXCollections.observableArrayList(listaDischi);
			tabellaDischi.setItems(dischiData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }
}