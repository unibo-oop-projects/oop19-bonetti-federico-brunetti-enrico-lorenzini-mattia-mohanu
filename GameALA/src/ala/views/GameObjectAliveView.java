package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public abstract class GameObjectAliveView extends DynamicGameObjectView{

	//Attributes:
    private static final Image IMG_EXPLOSION = new Image(LuciferBasicView.class.getResource( "/explosion.gif").toExternalForm());
    
    //Constructors:
    public GameObjectAliveView() {}
    
	public GameObjectAliveView(Pane layer, Image image, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, image, dynamicGameObjectModel);
	}
	
	//Methods:
	public void explode() {
		this.getImageView().setImage(IMG_EXPLOSION);
	}
}
