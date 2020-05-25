package ala.views;

import ala.models.DynamicGameObjectModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class MicheleVisualEntity extends GameObjectAliveView{
	private static Image imgExplosion = new Image(MicheleView.class.getResource( "/bigExplosion.gif").toExternalForm());

	public MicheleVisualEntity(Pane layer, Image image, DynamicGameObjectModel dynamicGameObjectModel) {
		super(layer, image, dynamicGameObjectModel);
	}
	
	public void explode() {
		this.getImageView().setImage(imgExplosion);
	}
}
