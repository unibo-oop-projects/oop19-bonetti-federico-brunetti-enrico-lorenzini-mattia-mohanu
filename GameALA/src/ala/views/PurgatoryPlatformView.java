package ala.views;

import ala.models.PlatformModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * PurgatoryPlatformView class
 * 
 */
public class PurgatoryPlatformView extends GameObjectView{
	//Attributes:
	private static final Image IMG_PURGATORY_PLATFORM = new Image(HellPlatformView.class.getResource("/PurgatoryPlatform.png").toExternalForm());
	private PlatformModel platformModel;

	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param platformModel
	  * 
	  */
	public PurgatoryPlatformView(Pane layer, PlatformModel platformModel) {
		super(layer, IMG_PURGATORY_PLATFORM, platformModel);
		this.platformModel = platformModel;
	}

	//Getters&Setters:
	public PlatformModel getPlatformModel() {
		return platformModel;
	}

	public void setPlatformModel(PlatformModel platformModel) {
		this.platformModel = platformModel;
	}
}
