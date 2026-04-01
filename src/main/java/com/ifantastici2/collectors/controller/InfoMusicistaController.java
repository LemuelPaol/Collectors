package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Disco;
import com.ifantastici2.collectors.domain.Musicista;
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

public class InfoMusicistaController implements Initializable, DataInitializable<Musicista> {
    @FXML
    private Button indietroButton;
    @FXML
    private Button nuovoDiscoButton;
    @FXML
    private Label nomeArte;
    @FXML
    private Label nomeLabel;
    @FXML
    private Label cognomeLabel;
    @FXML
    private Label dataNascitaLabel;
    @FXML
    private Label luogoNascitaLabel;
    @FXML
    private TableView<Disco> tabellaDischi;
    @FXML
    private TableColumn<Disco, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Disco, String> titoloTableColumn;
    @FXML
    private TableColumn<Disco, String> formatoTableColumn;
    @FXML
    private TableColumn<Disco, Button> visualizzaTableColumn;

    private Musicista musicista;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public InfoMusicistaController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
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
        visualizzaTableColumn.setCellValueFactory((CellDataFeatures<Disco, Button> param) -> {
			final Button visualizzaButton = new Button();
            visualizzaButton.setCursor(Cursor.HAND);
            
            SVGPath icon = new SVGPath();
            icon.setContent("M4 6a2 2 0 1 1 0 4 2 2 0 0 1 0-4m2.625.547a3 3 0 0 0-5.584.953H.5a.5.5 0 0 0 0 1h.541A3 3 0 0 0 7 8a1 1 0 0 1 2 0 3 3 0 0 0 5.959.5h.541a.5.5 0 0 0 0-1h-.541a3 3 0 0 0-5.584-.953A2 2 0 0 0 8 6c-.532 0-1.016.208-1.375.547M14 8a2 2 0 1 1-4 0 2 2 0 0 1 4 0");
            icon.setScaleX(1);
            icon.setScaleY(1);
            visualizzaButton.setGraphic(icon);

			visualizzaButton.setOnAction((ActionEvent event) -> {
				dispatcher.renderView("infoDiscoMusicista", param.getValue());
			});
			return new SimpleObjectProperty<Button>(visualizzaButton);
		});
    }
    
    @Override
    public void initializeData(Musicista musicista) {
        this.musicista = musicista;

        this.nomeArte.setText(musicista.getInfo().getNomeArte());
        this.nomeLabel.setText(musicista.getNome());
        this.cognomeLabel.setText(musicista.getCognome());
        this.dataNascitaLabel.setText(musicista.getDataNascita().toString());
        this.luogoNascitaLabel.setText(musicista.getLuogoNascita());

        try {
			List<Disco> listaDischi = implementation.findDischiByMusicista(musicista);
			ObservableList<Disco> dischiData = FXCollections.observableArrayList(listaDischi);
			tabellaDischi.setItems(dischiData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("musicisti", null);
    }

    @FXML
    public void nuovoDiscoAction(ActionEvent event) {
        Disco disco = new Disco();
        disco.setMusicista(musicista);
        dispatcher.renderView("addDisco", disco);
    }
}