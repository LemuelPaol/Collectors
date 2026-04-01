package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.domain.Disco;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class CercaController implements Initializable, DataInitializable<Collezionista> {
    @FXML
    private Button cercaButton;
    @FXML
    private TextField nomeArteField;
    @FXML
    private TextField titoloField;
    @FXML
    private CheckBox pubblicheBox;
    @FXML
    private CheckBox privateBox;
    @FXML
    private CheckBox condiviseBox;
    @FXML
    private TableView<Disco> tabellaDischi;
    @FXML
    private TableColumn<Disco, ImageView> immagineTableColumn;
    @FXML
    private TableColumn<Disco, String> titoloTableColumn;
    @FXML
    private TableColumn<Disco, String> musicistaTableColumn;
    @FXML
    private TableColumn<Disco, String> formatoTableColumn;
    @FXML
    private TableColumn<Disco, String> annoTableColumn;

    private Collezionista collezionista;
    private Query_JDBC implementation = BusinessFactory.getImplementation();


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cercaButton.disableProperty().bind(nomeArteField.textProperty().isEmpty().and(titoloField.textProperty().isEmpty()));

        tabellaDischi.setPlaceholder(new Label("Nessun risultato trovato."));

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
        musicistaTableColumn.setCellValueFactory((CellDataFeatures<Disco, String> param) -> {            
            String nomeArte = null;

            try {
                nomeArte = implementation.findMusicistaByDisco(param.getValue()).getInfo().getNomeArte();
            } catch (ApplicationException e) {
                System.err.println(e.getMessage());
            }

			return new SimpleStringProperty(nomeArte);
        });
    }

    @Override
    public void initializeData(Collezionista collezionista) {
        this.collezionista = collezionista;
    }

    @FXML
    public void cercaAction(ActionEvent event) {
        try {
            List<Disco> risultato = implementation.ricercaDischi(nomeArteField.getText(), titoloField.getText(), collezionista, pubblicheBox.isSelected(), privateBox.isSelected(), condiviseBox.isSelected());
            ObservableList<Disco> risultatoData = FXCollections.observableArrayList(risultato);
			tabellaDischi.setItems(risultatoData);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}