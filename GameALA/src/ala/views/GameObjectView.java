package ala.views;

import ala.models.GameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * GameObjectView class
 * 
 */
public abstract class GameObjectView {
	//Attributes:
    private ImageView imageView;
    private Pane layer;
    private GameObjectModel gameObjectModel;

    //Constructor:
    /**
	  * Constructor
	  * 
	  * @param layer
	  * @param image
	  * @param gameObjectModel
	  * 
	  */
	public GameObjectView(Pane layer, Image image, GameObjectModel gameObjectModel) {
        this.imageView = new ImageView(image);
        this.imageView.setRotate(gameObjectModel.getR());
        
        this.layer = layer;
        
        addToLayer();
        this.setTo(gameObjectModel.getX(), gameObjectModel.getY());

        this.gameObjectModel = gameObjectModel;
	}
	
	//Getters&Setters:
    public Pane getLayer() {
	    return layer;
    }
    
	public void setLayer(Pane layer) {
	    this.layer = layer;
    }
	
    public ImageView getImageView() {
	    return imageView;
    }
    
    public void setImageView(ImageView imageView) {
	    this.imageView = imageView;
    }
    
    /**
     * add image to layer
     * 
     */
    public void addToLayer() {
        this.layer.getChildren().add(this.imageView);
    }
    
    /**
     * remove image from layer
     * 
     */
    public void removeFromLayer() {
    	this.layer.getChildren().remove(this.imageView);
    }
    
    /**
     * relocate image
     * 
     * @param x
     * 		  x position of the object
     * @param y
     * 		  y position of the object
     */
    public void setTo(double x, double y) {
    	this.imageView.relocate(x, y);
    }

	public GameObjectModel getGameObjectModel() {
		return gameObjectModel;
	}

	public void setGameObjectModel(GameObjectModel gameObjectModel) {
		this.gameObjectModel = gameObjectModel;
	}
}
