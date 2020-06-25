package ala.views;

import ala.models.BackgroundPatternModel;
import ala.models.GameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * PurgatoryBossBackgroundView class
 * 
 */
public class PurgatoryBossBackgroundView extends GameObjectView {
	
	//Attributes:
	private static final Image PURGATORY_BACKGROUND = new Image(PurgatoryBossBackgroundView.class.getResource( "/PurgatoryBackground.png").toExternalForm());
	
	private BackgroundPatternModel backgroundPatternModel;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param backgroundLayer
	  * @param gameObjectyModel
	  * 
	  */
	public PurgatoryBossBackgroundView(Pane backgroundLayer, GameObjectModel gameObjectModel) {
		super(backgroundLayer, PURGATORY_BACKGROUND, gameObjectModel);
	}
	
	//Getters&Setters:
	public BackgroundPatternModel getBackgroundPatternModel() {
		return backgroundPatternModel;
	}

	public void setBackgroundPatternModel(BackgroundPatternModel backgroundPatternModel) {
		this.backgroundPatternModel = backgroundPatternModel;
	}
}
