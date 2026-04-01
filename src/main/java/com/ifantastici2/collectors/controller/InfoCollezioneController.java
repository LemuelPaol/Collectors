package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Coppia;
import com.ifantastici2.collectors.domain.Disco;
import com.ifantastici2.collectors.domain.Visibilita;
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
import javafx.scene.control.Label;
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

public class InfoCollezioneController implements Initializable, DataInitializable<Collezione> {
    @FXML
    private Label nomeCollezione;
    @FXML
    private Button indietroButton;
    @FXML
    private Button listaCollezionistiButton;
    @FXML
    private TableView<Disco> tabellaDischi;
    @FXML
    private TableColumn<Disco, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Disco, String> titoloTableColumn;
    @FXML
    private TableColumn<Disco, String> formatoTableColumn;
    @FXML
    private TableColumn<Disco, String> ndoppioniTableColumn;
    @FXML
    private TableColumn<Disco, String> statoTableColumn;
    @FXML
    private TableColumn<Disco, Button> eliminaTableColumn;
    @FXML
    private TableColumn<Disco, Button> visualizzaTableColumn;

    private Collezione collezione;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public InfoCollezioneController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaDischi.setPlaceholder(new Label("In questa collezione non ci sono dischi"));

        titoloTableColumn.setCellValueFactory(new PropertyValueFactory<>("titolo"));
        formatoTableColumn.setCellValueFactory(new PropertyValueFactory<>("formato"));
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
        ndoppioniTableColumn.setCellValueFactory((CellDataFeatures<Disco, String> param) -> {            
            String nDoppioni = null;

            try {
                nDoppioni = String.valueOf(implementation.findNumeroDoppioniByDiscoInCollezione(collezione, param.getValue()));
            } catch (ApplicationException e) {
                System.err.println(e.getMessage());
            }

			return new SimpleStringProperty(nDoppioni);
        });
        statoTableColumn.setCellValueFactory((CellDataFeatures<Disco, String> param) -> {            
            String stato = null;

            try {
                stato = implementation.findStatoByDiscoInCollezione(collezione, param.getValue());
            } catch (ApplicationException e) {
                System.err.println(e.getMessage());
            }

			return new SimpleStringProperty(stato);
        });
        eliminaTableColumn.setCellValueFactory((CellDataFeatures<Disco, Button> param) -> {
			final Button eliminaButton = new Button();
            eliminaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M2.146 2.854a.5.5 0 1 1 .708-.708L8 7.293l5.146-5.147a.5.5 0 0 1 .708.708L8.707 8l5.147 5.146a.5.5 0 0 1-.708.708L8 8.707l-5.146 5.147a.5.5 0 0 1-.708-.708L7.293 8z");
            icon.setScaleX(1);
            icon.setScaleY(1);
            eliminaButton.setGraphic(icon);

			eliminaButton.setOnAction((ActionEvent event) -> {
				try {
                    implementation.cancellaDiscoCollezione(collezione, param.getValue());
                } catch (ApplicationException e) {
                    System.err.println(e.getMessage());
                }

                dispatcher.renderView("infoCollezione", collezione);
			});
			return new SimpleObjectProperty<Button>(eliminaButton);
		});
        visualizzaTableColumn.setCellValueFactory((CellDataFeatures<Disco, Button> param) -> {
			final Button visualizzaButton = new Button();
            visualizzaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M4 6a2 2 0 1 1 0 4 2 2 0 0 1 0-4m2.625.547a3 3 0 0 0-5.584.953H.5a.5.5 0 0 0 0 1h.541A3 3 0 0 0 7 8a1 1 0 0 1 2 0 3 3 0 0 0 5.959.5h.541a.5.5 0 0 0 0-1h-.541a3 3 0 0 0-5.584-.953A2 2 0 0 0 8 6c-.532 0-1.016.208-1.375.547M14 8a2 2 0 1 1-4 0 2 2 0 0 1 4 0");
            icon.setScaleX(1);
            icon.setScaleY(1);
            visualizzaButton.setGraphic(icon);

			visualizzaButton.setOnAction((ActionEvent event) -> {
                Coppia<Collezione, Disco> coppia = new Coppia<>();
                coppia.setPrimo(collezione);
                coppia.setSecondo(param.getValue());
				dispatcher.renderView("infoDisco", coppia);
			});
			return new SimpleObjectProperty<Button>(visualizzaButton);
		});
    }

    @Override
    public void initializeData(Collezione collezione) {
        this.collezione = collezione;
        this.nomeCollezione.setText(collezione.getNome());

        /* Se la collezione è 'condivisa', mostra il pulsante relativo alla lista dei
        collezionisti con cui sto condividendo tale collezione. */
        if (collezione.getVisibilita() == Visibilita.Condivisa) {
            listaCollezionistiButton.setVisible(true);
        }

        try {
			List<Disco> listaDischi = implementation.findDischiByCollezione(collezione);
			ObservableList<Disco> dischiData = FXCollections.observableArrayList(listaDischi);
			tabellaDischi.setItems(dischiData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("collezioni", collezione.getCollezionista());
    }

    @FXML
    public void listaCollezionistiAction(ActionEvent event) {
        dispatcher.renderView("listaCollezionistiCondivisioni", collezione);
    }
}