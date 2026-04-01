package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Musicista;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.SVGPath;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class MusicistiController implements Initializable, DataInitializable<Musicista> {
    @FXML
    private Button nuovoMusicistaButton;
    @FXML
    private TableView<Musicista> tabellaMusicisti;
    @FXML
    private TableColumn<Musicista, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Musicista, String> pIVATableColumn;
    @FXML
    private TableColumn<Musicista, String> tipoTableColumn;
    @FXML
    private TableColumn<Musicista, Button> visualizzaTableColumn;

    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public MusicistiController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        immagineTableColumn.setCellValueFactory((CellDataFeatures<Musicista, ImageView> param) -> {
            ImageView immagine = new ImageView();
            immagine.setImage(new Image("file:src/main/resources/immagini/icona_musicista.png"));
            return new SimpleObjectProperty<>(immagine);
        });
        pIVATableColumn.setCellValueFactory((CellDataFeatures<Musicista, String> param) -> {            
            String pIVA = null;

            try {
                pIVA = String.valueOf(implementation.findMusicistaByID(param.getValue()).getpIVA());
            } catch (ApplicationException e) {
                System.err.println(e.getMessage());
            }

			return new SimpleStringProperty(pIVA);
        });
        tipoTableColumn.setCellValueFactory((CellDataFeatures<Musicista, String> param) -> {            
            String tipo = null;

            try {
                tipo = implementation.findMusicistaByID(param.getValue()).getTipo().toString().substring(1, implementation.findMusicistaByID(param.getValue()).getTipo().toString().length() - 1);
            } catch (ApplicationException e) {
                System.err.println(e.getMessage());
            }

			return new SimpleStringProperty(tipo);
        });
        visualizzaTableColumn.setCellValueFactory((CellDataFeatures<Musicista, Button> param) -> {
			final Button visualizzaButton = new Button();
            visualizzaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M4 6a2 2 0 1 1 0 4 2 2 0 0 1 0-4m2.625.547a3 3 0 0 0-5.584.953H.5a.5.5 0 0 0 0 1h.541A3 3 0 0 0 7 8a1 1 0 0 1 2 0 3 3 0 0 0 5.959.5h.541a.5.5 0 0 0 0-1h-.541a3 3 0 0 0-5.584-.953A2 2 0 0 0 8 6c-.532 0-1.016.208-1.375.547M14 8a2 2 0 1 1-4 0 2 2 0 0 1 4 0");
            icon.setScaleX(1);
            icon.setScaleY(1);
            visualizzaButton.setGraphic(icon);

			visualizzaButton.setOnAction((ActionEvent event) -> {
				dispatcher.renderView("infoMusicista", param.getValue());
			});
			return new SimpleObjectProperty<Button>(visualizzaButton);
		});

        try {
			List<Musicista> listaMusicisti = implementation.findAllMusicisti();
			ObservableList<Musicista> musicistiData = FXCollections.observableArrayList(listaMusicisti);
			tabellaMusicisti.setItems(musicistiData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void nuovoMusicistaAction(ActionEvent event) {
        Musicista musicista = new Musicista();
        dispatcher.renderView("addMusicista", musicista);
    }
}