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
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.SVGPath;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class CollezioniController implements Initializable, DataInitializable<Collezionista> {
    @FXML
    private Button nuovaCollezioneButton;
    @FXML
    private TableView<Collezione> tabellaCollezioni;
    @FXML
    private TableColumn<Collezione, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Collezione, String> nomeTableColumn;
    @FXML
    private TableColumn<Collezione, String> visibilitaTableColumn;
    @FXML
    private TableColumn<Collezione, Button> modificaTableColumn;
    @FXML
    private TableColumn<Collezione, Button> eliminaTableColumn;
    @FXML
    private TableColumn<Collezione, Button> visualizzaTableColumn;

    private Collezionista collezionista;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public CollezioniController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaCollezioni.setPlaceholder(new Label("Non hai nessuna collezione\nCreala ora!"));

        nomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        visibilitaTableColumn.setCellValueFactory(new PropertyValueFactory<>("visibilita"));
        immagineTableColumn.setCellValueFactory((CellDataFeatures<Collezione, ImageView> param) -> {
            ImageView immagine = new ImageView();
            immagine.setImage(new Image("file:src/main/resources/immagini/logo_nero.png"));
            return new SimpleObjectProperty<>(immagine);
        });
        modificaTableColumn.setCellValueFactory((CellDataFeatures<Collezione, Button> param) -> {
			final Button modificaButton = new Button();
            modificaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325");
            icon.setScaleX(1);
            icon.setScaleY(1);
            modificaButton.setGraphic(icon);

			modificaButton.setOnAction((ActionEvent event) -> {
				dispatcher.renderView("addEditCollezione", param.getValue());
			});
			return new SimpleObjectProperty<Button>(modificaButton);
		});
        eliminaTableColumn.setCellValueFactory((CellDataFeatures<Collezione, Button> param) -> {
			final Button eliminaButton = new Button();
            eliminaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M2.146 2.854a.5.5 0 1 1 .708-.708L8 7.293l5.146-5.147a.5.5 0 0 1 .708.708L8.707 8l5.147 5.146a.5.5 0 0 1-.708.708L8 8.707l-5.146 5.147a.5.5 0 0 1-.708-.708L7.293 8z");
            icon.setScaleX(1);
            icon.setScaleY(1);
            eliminaButton.setGraphic(icon);

			eliminaButton.setOnAction((ActionEvent event) -> {
				try {
                    implementation.cancellaCollezione(param.getValue());
                } catch (ApplicationException e) {
                    System.err.println(e.getMessage());
                }

                dispatcher.renderView("collezioni", collezionista);
			});
			return new SimpleObjectProperty<Button>(eliminaButton);
		});
        visualizzaTableColumn.setCellValueFactory((CellDataFeatures<Collezione, Button> param) -> {
			final Button visualizzaButton = new Button();
            visualizzaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M4 6a2 2 0 1 1 0 4 2 2 0 0 1 0-4m2.625.547a3 3 0 0 0-5.584.953H.5a.5.5 0 0 0 0 1h.541A3 3 0 0 0 7 8a1 1 0 0 1 2 0 3 3 0 0 0 5.959.5h.541a.5.5 0 0 0 0-1h-.541a3 3 0 0 0-5.584-.953A2 2 0 0 0 8 6c-.532 0-1.016.208-1.375.547M14 8a2 2 0 1 1-4 0 2 2 0 0 1 4 0");
            icon.setScaleX(1);
            icon.setScaleY(1);
            visualizzaButton.setGraphic(icon);

			visualizzaButton.setOnAction((ActionEvent event) -> {
				dispatcher.renderView("infoCollezione", param.getValue());
			});
			return new SimpleObjectProperty<Button>(visualizzaButton);
		});
    }

    @Override
    public void initializeData(Collezionista collezionista) {
        this.collezionista = collezionista;

        try {
			List<Collezione> listaCollezioni = implementation.findCollezioniByCollezionista(collezionista);
			ObservableList<Collezione> collezioniData = FXCollections.observableArrayList(listaCollezioni);
			tabellaCollezioni.setItems(collezioniData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void nuovaCollezioneAction(ActionEvent event) {
        Collezione collezione = new Collezione();
        collezione.setCollezionista(collezionista);
        dispatcher.renderView("addEditCollezione", collezione);
    }
}