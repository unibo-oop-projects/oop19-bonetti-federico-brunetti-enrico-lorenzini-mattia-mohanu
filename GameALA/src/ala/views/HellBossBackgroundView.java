package ala.views;

import ala.models.BackgroundPatternModel;
import ala.models.GameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * HellBossBackgroundView class
 * 
 */
public class HellBossBackgroundView extends GameObjectView{

	//Attributes:
	private static final Image HELL_BACKGROUND = new Image(HellBossBackgroundView.class.getResource( "/background.png").toExternalForm());
	
	private BackgroundPatternModel backgroundPatternModel;
	
	/**
	  * Constructor
	  * 
	  * @param backgroundLayer
	  * @param gameObjectModel
	  * 
	  */
	public HellBossBackgroundView(Pane backgroundLayer, GameObjectModel gameObjectModel) {
		super(backgroundLayer, HELL_BACKGROUND, gameObjectModel);
	}
	
	//Getters&Setters:
	public BackgroundPatternModel getBackgroundPatternModel() {
		return backgroundPatternModel;
	}

	public void setBackgroundPatternModel(BackgroundPatternModel backgroundPatternModel) {
		this.backgroundPatternModel = backgroundPatternModel;
	}
	
}
