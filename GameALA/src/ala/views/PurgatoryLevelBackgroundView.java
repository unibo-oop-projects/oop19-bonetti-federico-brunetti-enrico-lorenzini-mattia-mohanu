package ala.views;

import ala.models.BackgroundPatternModel;
import ala.models.GameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * PurgatoryLevelBackgroundView class
 * 
 */
public class PurgatoryLevelBackgroundView extends GameObjectView{
	//Attributes:
	private static final Image PURGATORY_BACKGROUND = new Image(PurgatoryLevelBackgroundView.class.getResource( "/PurgatoryNormalBackground.png").toExternalForm());
	
	private BackgroundPatternModel backgroundPatternModel;
	
	//Constructors:
	/**
	  * Constructor
	  * 
	  * @param backgroundLayer
	  * @param gameObjectyModel
	  * 
	  */
	public PurgatoryLevelBackgroundView(Pane backgroundLayer, GameObjectModel gameObjectModel) {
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
