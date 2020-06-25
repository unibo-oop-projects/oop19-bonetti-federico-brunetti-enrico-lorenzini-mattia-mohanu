package ala.views;

import ala.models.BackgroundPatternModel;
import ala.models.GameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * HellLevelBackgroundView class
 * 
 */
public class HellLevelBackgroundView extends GameObjectView{

	//Attributes:
	private static final Image HELL_LEVEL_BACKGROUND = new Image(HellLevelBackgroundView.class.getResource( "/HellBackground.png").toExternalForm());
	
	private BackgroundPatternModel backgroundPatternModel;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param gameObjectModel
	  * 
	  */
	public HellLevelBackgroundView(Pane layer, GameObjectModel gameObjectModel) {
		super(layer, HELL_LEVEL_BACKGROUND, gameObjectModel);
		// TODO Auto-generated constructor stub
	}
	
	//Getters&Setters:
	public BackgroundPatternModel getBackgroundPatternModel() {
		return backgroundPatternModel;
	}

	public void setBackgroundPatternModel(BackgroundPatternModel backgroundPatternModel) {
		this.backgroundPatternModel = backgroundPatternModel;
	}

}
