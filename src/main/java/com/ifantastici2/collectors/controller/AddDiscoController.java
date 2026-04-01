package com.ifantastici2.collectors.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.business.BusinessFactory;
import com.ifantastici2.collectors.business.JDBC.ApplicationException;
import com.ifantastici2.collectors.business.JDBC.Query_JDBC;
import com.ifantastici2.collectors.domain.Disco;
import com.ifantastici2.collectors.domain.EtichettaDiscografica;
import com.ifantastici2.collectors.domain.Formato;
import com.ifantastici2.collectors.domain.Genere;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class AddDiscoController implements Initializable, DataInitializable<Disco> {
    @FXML
    private Label avvisoLabel;
    @FXML
    private ImageView copertinaDisco;
    @FXML
    private Button indietroButton;
    @FXML
    private Button confermaButton;
    @FXML
    private TextField titoloField;
    @FXML
    private TextField barcodeField;
    @FXML
    private TextField annoField;
    @FXML
    private ComboBox<Formato> formatoBox;
    @FXML
    private ComboBox<Genere> genereBox;
    @FXML
    private ComboBox<EtichettaDiscografica> etichettaDiscograficaBox;

    private String percorso_copertina;
    private Disco disco;
    private Query_JDBC implementation = BusinessFactory.getImplementation();
    private ViewDispatcher dispatcher;


    public AddDiscoController() {
        dispatcher = ViewDispatcher.getInstance();
    }
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        formatoBox.getItems().addAll(Formato.values());

        try {
            genereBox.getItems().addAll(implementation.findAllGeneri());
            etichettaDiscograficaBox.getItems().addAll(implementation.findAllEtichette());
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }

        confermaButton.disableProperty().bind(copertinaDisco.imageProperty().isNull().or(titoloField.textProperty().isEmpty()
                                                                                     .or(barcodeField.textProperty().isEmpty()
                                                                                     .or(annoField.textProperty().isEmpty()
                                                                                     .or(formatoBox.valueProperty().isNull()
                                                                                     .or(genereBox.valueProperty().isNull()
                                                                                     .or(etichettaDiscograficaBox.valueProperty().isNull())))))));
    }

    @Override
    public void initializeData(Disco disco) {
        this.disco = disco;
    }

    @FXML
    public void caricaCopertinaDisco(MouseEvent event) {
        FileChooser selezionaCopertina = new FileChooser();
		selezionaCopertina.setTitle("Seleziona la copertina dal tuo computer");
		selezionaCopertina.getExtensionFilters().addAll(new ExtensionFilter("File immagine", "*.png", "*.jpg", "*.jpeg", "*.gif"));
		File file = selezionaCopertina.showOpenDialog(null);
		
		/* Se l'immagine selezionata dal filesystem non è nulla, impostala come immagine
		   della ImageView. */
		if (file != null) {
            percorso_copertina = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "immagini" + File.separator + "copertine_dischi" + File.separator + file.getName();
            try (FileInputStream in = new FileInputStream(file);
				FileOutputStream out = new FileOutputStream(percorso_copertina);) {
                    int c;
                    
                    while ((c = in.read()) != -1) {
                        out.write(c);
                    }
			} catch (IOException e) {
				e.printStackTrace();
			}
                    
			Image immagineSelezionata = new Image(file.toURI().toString());
			copertinaDisco.setImage(immagineSelezionata);
		}
    }

    @FXML
    public void indietroAction(ActionEvent event) {
        dispatcher.renderView("infoMusicista", disco.getMusicista());
    }

    @FXML
    public void confermaAction(ActionEvent event) {
        try {
            disco.setTitolo(titoloField.getText());
            disco.setBarcode(barcodeField.getText());
            disco.setAnno(Integer.parseInt(annoField.getText()));
            disco.setFormato(formatoBox.getValue());
            disco.setGenere(genereBox.getValue());
            
            implementation.aggiungiDiscoEtichettaCopertina(disco, etichettaDiscograficaBox.getValue(), "file:" + percorso_copertina);
            dispatcher.renderView("infoMusicista", disco.getMusicista());
        } catch(NumberFormatException e) {
            avvisoLabel.setVisible(true);
        } catch (ApplicationException e) {
            System.err.println(e.getMessage());
        }
    }
}