package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * CerberoBodyPartView class
 * 
 */
public class CerberoBodyPartView extends GameObjectAliveView {
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param image
	  * @param dynamicGameObjectModel
	  * 
	  */
	public CerberoBodyPartView(Pane layer, Image image, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, image, dynamicGameObjectModel);
	}
}
