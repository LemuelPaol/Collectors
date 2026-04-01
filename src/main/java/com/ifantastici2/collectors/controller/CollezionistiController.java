package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class CollezionistiController implements Initializable, DataInitializable<Object> {
    @FXML
    private Button nuovoCollezionistaButton;
    @FXML
    private TableView<Collezionista> tabellaCollezionisti;
    @FXML
    private TableColumn<Collezionista, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Collezionista, String> nicknameTableColumn;
    @FXML
    private TableColumn<Collezionista, String> emailTableColumn;

    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public CollezionistiController() {
        dispatcher = ViewDispatcher.getInstance();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        nicknameTableColumn.setCellValueFactory(new PropertyValueFactory<>("nickname"));
        emailTableColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        immagineTableColumn.setCellValueFactory((CellDataFeatures<Collezionista, ImageView> param) -> {
            ImageView immagine = new ImageView();
            immagine.setImage(new Image("file:src/main/resources/immagini/collezionista.png"));
            return new SimpleObjectProperty<>(immagine);
        });

        try {
			List<Collezionista> listaCollezionisti = implementation.findAllCollezionisti();

            // Rimuoviamo dalla lista sé stesso (ovvero l'amministratore).
            Iterator<Collezionista> itr = listaCollezionisti.iterator();
            while (itr.hasNext()) {
                Collezionista c = itr.next();
                if (c.getNickname().equals("admin") && c.getEmail().equals("admin")) itr.remove();
            }

			ObservableList<Collezionista> collezionistiData = FXCollections.observableArrayList(listaCollezionisti);
			tabellaCollezionisti.setItems(collezionistiData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }

    @FXML
    public void nuovoCollezionistaAction(ActionEvent event) {
        dispatcher.renderView("addCollezionista", null);
    }
}