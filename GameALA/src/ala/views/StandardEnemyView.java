package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class StandardEnemyView extends GameObjectAliveView {
	
	public StandardEnemyView(Pane layer, Image image, StandardEnemyModel standardEnemyModel) {
		super(layer, image, standardEnemyModel);
	}
}

