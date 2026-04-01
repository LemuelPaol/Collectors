package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezione;
import com.ifantastici2.collectors.domain.Collezionista;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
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

public class CondivisioniController implements Initializable, DataInitializable<Collezionista> {
    @FXML
    private TableView<Collezione> tabellaCollezioni;
    @FXML
    private TableColumn<Collezione, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Collezione, String> nomeTableColumn;
    @FXML
    private TableColumn<Collezione, String> visibilitaTableColumn;

    private Query_JDBC implementation = BusinessFactory.getImplementation();


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tabellaCollezioni.setPlaceholder(new Label("Non ci sono collezioni condivise con te"));

        nomeTableColumn.setCellValueFactory(new PropertyValueFactory<>("nome"));
        visibilitaTableColumn.setCellValueFactory(new PropertyValueFactory<>("visibilita"));
        immagineTableColumn.setCellValueFactory((CellDataFeatures<Collezione, ImageView> param) -> {
            ImageView immagine = new ImageView();
            immagine.setImage(new Image("file:src/main/resources/immagini/logo_nero.png"));
            return new SimpleObjectProperty<>(immagine);
        });
    }
    
    @Override
    public void initializeData(Collezionista collezionista) {
        try {
			List<Collezione> listaCollezioni = implementation.findCollezioniCondiviseWithCollezionista(collezionista);
			ObservableList<Collezione> collezioniData = FXCollections.observableArrayList(listaCollezioni);
			tabellaCollezioni.setItems(collezioniData);
		} catch (ApplicationException e) {
			System.err.println(e.getMessage());
		}
    }
}