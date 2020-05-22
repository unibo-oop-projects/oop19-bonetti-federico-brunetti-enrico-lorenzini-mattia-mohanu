package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class MoonView extends DynamicGameObjectView {
	private final static Image imgMoon = new Image(MoonView.class.getResource("/moon.png").toExternalForm());
	
	public MoonView(Pane layer, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, imgMoon, dynamicGameObjectModel);
	}
}
