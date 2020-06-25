package ala.views;

import ala.models.BackgroundPatternModel;
import ala.models.GameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * ParadiseBossBackgroundView class
 * 
 */
public class ParadiseBossBackgroundView extends GameObjectView{
    
	//Attributes:
	private static final Image PARADISE_BOSS_BACKGROUND = new Image(ParadiseBossBackgroundView.class.getResource( "/backgroundSky.png").toExternalForm());
	
	private BackgroundPatternModel backgroundPatternModel;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param backgroundLayer
	  * @param gameObjectModel
	  * 
	  */
	public ParadiseBossBackgroundView(Pane backgroundLayer, GameObjectModel gameObjectModel) {
		super(backgroundLayer, PARADISE_BOSS_BACKGROUND, gameObjectModel);
	}
	
	//Getters&Setters:
	public BackgroundPatternModel getBackgroundPatternModel() {
		return backgroundPatternModel;
	}

	public void setBackgroundPatternModel(BackgroundPatternModel backgroundPatternModel) {
		this.backgroundPatternModel = backgroundPatternModel;
	}
	
}
