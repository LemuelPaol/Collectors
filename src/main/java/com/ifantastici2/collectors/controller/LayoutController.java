package com.ifantastici2.collectors.controller;

import java.net.URL;
import java.util.ResourceBundle;
import com.ifantastici2.collectors.domain.Amministratore;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.domain.Persona;
import com.ifantastici2.collectors.view.ViewDispatcher;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class LayoutController implements Initializable, DataInitializable<Persona> {	
	private Persona persona;
	private ViewDispatcher dispatcher;
	
	 /* Il primo parametro denota il nome della voce di menù, il
	    secondo parametro denota il nome della vista (in formato FXML)
	    da visualizzare e il terzo parametro denota l'icona associata alla
	    voce di menù. */
	
	// Mostra il menù dell'amministratore.
	private static final MenuElement[] MENU_AMMINISTRATORE = {
			new MenuElement("Gestisci musicisti", "musicisti", "M8 1a5 5 0 0 0-5 5v1h1a1 1 0 0 1 1 1v3a1 1 0 0 1-1 1H3a1 1 0 0 1-1-1V6a6 6 0 1 1 12 0v6a2.5 2.5 0 0 1-2.5 2.5H9.366a1 1 0 0 1-.866.5h-1a1 1 0 1 1 0-2h1a1 1 0 0 1 .866.5H11.5A1.5 1.5 0 0 0 13 12h-1a1 1 0 0 1-1-1V8a1 1 0 0 1 1-1h1V6a5 5 0 0 0-5-5"),
			new MenuElement("Gestisci collezionisti", "collezionisti", "M7 14s-1 0-1-1 1-4 5-4 5 3 5 4-1 1-1 1zm4-6a3 3 0 1 0 0-6 3 3 0 0 0 0 6m-5.784 6A2.24 2.24 0 0 1 5 13c0-1.355.68-2.75 1.936-3.72A6.3 6.3 0 0 0 5 9c-4 0-5 3-5 4s1 1 1 1zM4.5 8a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5"),
			new MenuElement("Gestisci etichette", "etichette", "M2 1a1 1 0 0 0-1 1v4.586a1 1 0 0 0 .293.707l7 7a1 1 0 0 0 1.414 0l4.586-4.586a1 1 0 0 0 0-1.414l-7-7A1 1 0 0 0 6.586 1zm4 3.5a1.5 1.5 0 1 1-3 0 1.5 1.5 0 0 1 3 0"),
			new MenuElement("Statistiche", "statistiche", "M11 2a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1v12h.5a.5.5 0 0 1 0 1H.5a.5.5 0 0 1 0-1H1v-3a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1v3h1V7a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1v7h1z")
	};

	// Mostra il menù del collezionista.
	private static final MenuElement[] MENU_COLLEZIONISTA = {
			new MenuElement("Le mie collezioni", "collezioni", "M2.5 3.5a.5.5 0 0 1 0-1h11a.5.5 0 0 1 0 1zm2-2a.5.5 0 0 1 0-1h7a.5.5 0 0 1 0 1zM0 13a1.5 1.5 0 0 0 1.5 1.5h13A1.5 1.5 0 0 0 16 13V6a1.5 1.5 0 0 0-1.5-1.5h-13A1.5 1.5 0 0 0 0 6zm6.258-6.437a.5.5 0 0 1 .507.013l4 2.5a.5.5 0 0 1 0 .848l-4 2.5A.5.5 0 0 1 6 12V7a.5.5 0 0 1 .258-.437"),
			new MenuElement("Condivise con te", "condivisioni", "M11 2.5a2.5 2.5 0 1 1 .603 1.628l-6.718 3.12a2.5 2.5 0 0 1 0 1.504l6.718 3.12a2.5 2.5 0 1 1-.488.876l-6.718-3.12a2.5 2.5 0 1 1 0-3.256l6.718-3.12A2.5 2.5 0 0 1 11 2.5"),
			new MenuElement("Scopri", "scopri", "M15.5 8.516a7.5 7.5 0 1 1-9.462-7.24A1 1 0 0 1 7 0h2a1 1 0 0 1 .962 1.276 7.5 7.5 0 0 1 5.538 7.24m-3.61-3.905L6.94 7.439 4.11 12.39l4.95-2.828 2.828-4.95z"),
			new MenuElement("Cerca", "cerca", "M11.742 10.344a6.5 6.5 0 1 0-1.397 1.398h-.001q.044.06.098.115l3.85 3.85a1 1 0 0 0 1.415-1.414l-3.85-3.85a1 1 0 0 0-.115-.1zM12 6.5a5.5 5.5 0 1 1-11 0 5.5 5.5 0 0 1 11 0")
	};
	
	@FXML
	private VBox menuBar;
	@FXML
	private Label tipoPersona;
	@FXML
	private SVGPath uscita;
		
	
	public LayoutController() {
		dispatcher = ViewDispatcher.getInstance();
	}

	@Override
	public void initialize(URL url, ResourceBundle resourceBundle) {}
	
	@Override
	public void initializeData(Persona persona) {
		this.persona = persona;

		/* Se la persona che effettua l'accesso è l'amministratore,
		   compariranno tutte le voci di menù dell'amministratore. */
		if (persona instanceof Amministratore) {
			for (MenuElement menu : MENU_AMMINISTRATORE) {
				tipoPersona.setText("Amministratore");
				menuBar.getChildren().add(createButton(menu));
			}
		}
		
		/* Se la persona che effettua l'accesso, invece, è un qualsiasi
		   collezionista, compariranno tutte le voci di menù del collezionista. */
		if (persona instanceof Collezionista) {
			for (MenuElement menu : MENU_COLLEZIONISTA) {
				Collezionista collezionista = (Collezionista) persona;
				tipoPersona.setText(collezionista.getNickname());
				menuBar.getChildren().add(createButton(menu));
			}
		}
	}
	
	private Button createButton(MenuElement viewItem) {
		/* Come parametro del Button, mettiamo uno spazio prima del nome per
		spaziare l'icona dal testo. */
		Button button = new Button(" " + viewItem.getNome());

		// Creiamo l'icona.
		SVGPath icon = new SVGPath();
        icon.setContent(viewItem.getIcona());
        icon.setScaleX(1);
        icon.setScaleY(1);
		// Imposta l'icona nella voce di menù prima del nome.
		button.setGraphic(icon);

		// Permette di mostrare una vista generica al centro del layout facendo click sulla voce di menù.
		button.setOnAction((ActionEvent event) -> {
			dispatcher.renderView(viewItem.getVista(), persona);
		});

		return button;
	}
	
	@FXML
	public void uscitaAction(MouseEvent event) {
		dispatcher.esci();
	}
}