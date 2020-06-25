package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * GameObjectAliveView class
 * 
 */
public abstract class GameObjectAliveView extends DynamicGameObjectView{

	//Attributes:
    private static final Image IMG_EXPLOSION = new Image(LuciferBasicView.class.getResource( "/explosion.gif").toExternalForm());
    
    //Constructor:
    /**
	  * Constructor
	  * 
	  * @param layer
	  * @param image
	  * @param dynamicGameObjectModel
	  * 
	  */
	public GameObjectAliveView(Pane layer, Image image, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, image, dynamicGameObjectModel);
	}
	
    //Getters and setters
	public void explode() {
		this.getImageView().setImage(IMG_EXPLOSION);
	}
}
