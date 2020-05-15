package ala.views;

import ala.models.HellPlatformModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellPlatformView extends GameObjectView{
	//Attributes:
	private static final Image IMG_HELL_PLATFORM = new Image(HellPlatformView.class.getResource("/HellPlatform.gif").toExternalForm());
	private HellPlatformModel hellPlatformModel;

	//Constructor:
	public HellPlatformView(Pane layer, HellPlatformModel hellPlatformModel) {
		super(layer, IMG_HELL_PLATFORM, hellPlatformModel);
		this.hellPlatformModel = hellPlatformModel;
	}

	//Getters&Setters:
	public HellPlatformModel getHellPlatformModel() {
		return hellPlatformModel;
	}

	public void setHellPlatformModel(HellPlatformModel hellPlatformModel) {
		this.hellPlatformModel = hellPlatformModel;
	}
}
