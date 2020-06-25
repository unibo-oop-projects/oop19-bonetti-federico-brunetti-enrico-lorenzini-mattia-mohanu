package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * MoonView class
 * 
 */
public class MoonView extends DynamicGameObjectView {
	//Attributes:
	private final static Image imgMoon = new Image(MoonView.class.getResource("/moon.png").toExternalForm());
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param dynamicGameObjectModel
	  * 
	  */
	public MoonView(Pane layer, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, imgMoon, dynamicGameObjectModel);
	}
}
