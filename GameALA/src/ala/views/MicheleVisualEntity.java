package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * MicheleVisualEntity class
 * 
 */
public class MicheleVisualEntity extends GameObjectAliveView{
	//Attributes:
	private static Image imgExplosion = new Image(MicheleView.class.getResource( "/bigExplosion.gif").toExternalForm());

	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param image
	  * @param dynamicGameObjectModel
	  * 
	  */
	public MicheleVisualEntity(Pane layer, Image image, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, image, dynamicGameObjectModel);
	}
	
	//Getters and setters:
	public void explode() {
		this.getImageView().setImage(imgExplosion);
	}
}
