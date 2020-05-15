package ala.views;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class BackgroundView {

	//Attributes:
	//private static Image HELL_BACKGROUND;
	private static final Image HELL_BOSS_BACKGROUND = new Image( BackgroundView.class.getResource( "/background.png").toExternalForm());
	private ImageView imageView;
	private Pane backgroundLayer;
	
	//Constructor:
	public BackgroundView (Pane BACKGROUND_LAYER){
		this.imageView = new ImageView(HELL_BOSS_BACKGROUND);
        addToLayer();
	}
	
	//Methods:
    public void addToLayer() {
        this.backgroundLayer.getChildren().add(this.imageView);
    }

}
