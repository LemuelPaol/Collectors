package com.ifantastici2.collectors.view;

import java.io.IOException;
import com.ifantastici2.collectors.controller.DataInitializable;
import com.ifantastici2.collectors.domain.Amministratore;
import com.ifantastici2.collectors.domain.Collezionista;
import com.ifantastici2.collectors.domain.Persona;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class ViewDispatcher {
	private static final String RESOURCE_BASE = "/viste/";
	private static final String FXML_SUFFIX = ".fxml";

	private static ViewDispatcher instance = new ViewDispatcher();

	private Stage stage;
	private BorderPane layout;
	
	private ViewDispatcher() {}

	// Mostra la schermata di benvenuto.
	public void benvenuto(Stage stage) throws ViewException {
		this.stage = stage;
		Parent benvenutoView = loadView("benvenuto").getView();
		Scene scene = new Scene(benvenutoView);
		stage.setScene(scene);

		stage.centerOnScreen();
		stage.setResizable(false);
		stage.setTitle("Collectors");
		stage.getIcons().add(new Image("file:src/main/resources/immagini/logo.png"));
		stage.show();
	}

	// Mostra la schermata di accesso.
	public void accedi() {
		try {
			Parent accessoView = loadView("accedi").getView();
			Scene scene = new Scene(accessoView);
			stage.setScene(scene);

			stage.centerOnScreen();
			stage.setResizable(false);
			stage.setTitle("Collectors");
			stage.getIcons().add(new Image("file:src/main/resources/immagini/logo.png"));
		} catch (ViewException e) {
			renderError(e);
		}
	}

	// Mostra la schermata di registrazione.
	public void registrati() {
		try {
			Parent registrazioneView = loadView("registrati").getView();
			Scene scene = new Scene(registrazioneView);
			stage.setScene(scene);

			stage.centerOnScreen();
			stage.setResizable(false);
			stage.setTitle("Collectors");
			stage.getIcons().add(new Image("file:src/main/resources/immagini/logo.png"));
		} catch (ViewException e) {
			renderError(e);
		}
	}

	// Metodo che mostra la schermata principale.
	public void accessoEffettuato(Persona persona) {
		try {
			View<Persona> layoutView = loadView("layout");
			DataInitializable<Persona> layoutController = layoutView.getController();
			layoutController.initializeData(persona);

			layout = (BorderPane) layoutView.getView();

			if (persona instanceof Amministratore)
				renderView("musicisti", persona);
			if (persona instanceof Collezionista)
				renderView("collezioni", persona);

			Scene scene = new Scene(layout);
			stage.setScene(scene);

			stage.centerOnScreen();
			stage.setResizable(false);
			stage.setTitle("Collectors");
			stage.getIcons().add(new Image("file:src/main/resources/immagini/logo.png"));
		} catch (ViewException e) {
			renderError(e);
		}
	}

	// Metodo che effettua il logout.
	public void esci() {
		try {
			Parent benvenutoView = loadView("benvenuto").getView();
			Scene scene = new Scene(benvenutoView);
			stage.setScene(scene);

			stage.centerOnScreen();
			stage.setResizable(false);
			stage.setTitle("Collectors");
			stage.getIcons().add(new Image("file:src/main/resources/immagini/logo.png"));
		} catch (ViewException e) {
			renderError(e);
		}
	}

	// Metodo che permette di mostrare una vista generica al centro del layout.
	public <T> void renderView(String viewName, T data) {
		try {
			View<T> view = loadView(viewName);
			DataInitializable<T> controller = view.getController();
			controller.initializeData(data);
			layout.setCenter(view.getView());
		} catch (ViewException e) {
			renderError(e);
		}
	}

	public void renderError(Exception e) {
		e.printStackTrace();
		System.exit(1);
	}

	public static ViewDispatcher getInstance() {
		return instance;
	}

	private <T> View<T> loadView(String viewName) throws ViewException {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource(RESOURCE_BASE + viewName + FXML_SUFFIX));
			Parent parent = (Parent) loader.load();
			return new View<>(parent, loader.getController());

		} catch (IOException ex) {
			throw new ViewException(ex);
		}
	}
}