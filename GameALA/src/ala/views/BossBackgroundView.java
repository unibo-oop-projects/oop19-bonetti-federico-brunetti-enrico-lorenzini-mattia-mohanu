package ala.views;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public abstract class BossBackgroundView{
	//Attributes: 
	private ImageView backgroundImageView;
    private Pane backgroundLayer;
    private static final int X = 0;
    private static final int Y = 0;
    

    //Constructor:
	public BossBackgroundView (Pane BACKGROUND_LAYER, Image backgroundImage){
		 this.backgroundImageView = new ImageView(backgroundImage);
	        
		 backgroundLayer = BACKGROUND_LAYER;
		 
	     addToLayer();
	     this.setTo(X, Y);
	}
	
	//Methods:
    public void addToLayer() {
        this.backgroundLayer.getChildren().add(this.backgroundImageView);
    }

    public void removeFromLayer() {
    	this.backgroundLayer.getChildren().remove(this.backgroundImageView);
    }
    
    public void setTo(double x, double y) {
    	this.backgroundImageView.relocate(x, y);
    }

	public ImageView getBackgroundImageView() {
		return backgroundImageView;
	}

	public void setBackgroundImageView(ImageView backgroundImageView) {
		this.backgroundImageView = backgroundImageView;
	}
}
