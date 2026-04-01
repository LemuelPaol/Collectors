package com.ifantastici2.collectors.view;

import com.ifantastici2.collectors.controller.DataInitializable;
import javafx.scene.Parent;

/** 
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class View<T> {
	private Parent view;
	private DataInitializable<T> controller;

	public View(Parent view, DataInitializable<T> controller) {
		super();
		this.view = view;
		this.controller = controller;
	}

	public Parent getView() {
		return view;
	}

	public void setView(Parent view) {
		this.view = view;
	}

	public DataInitializable<T> getController() {
		return controller;
	}
	
	public void setController(DataInitializable<T> controller) {
		this.controller = controller;
	}
}