package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * StandardEnemyView class
 * 
 */
public abstract class StandardEnemyView extends GameObjectAliveView {
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param image
	  * @param standardEnemyModel
	  * 
	  */
	public StandardEnemyView(Pane layer, Image image, StandardEnemyModel standardEnemyModel) {
		super(layer, image, standardEnemyModel);
	}
}

