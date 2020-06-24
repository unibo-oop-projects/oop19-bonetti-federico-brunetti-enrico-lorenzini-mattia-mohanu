package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * StandardEnemyView class
 * 
 */
public abstract class StandardEnemyView extends GameObjectAliveView {
	
	//Constructor:
	public StandardEnemyView(Pane layer, Image image, StandardEnemyModel standardEnemyModel) {
		super(layer, image, standardEnemyModel);
	}
}

