package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellWalkingEnemyView extends StandardEnemyView {

	private static final Image HELL_ENEMY_WALKING_LEFT = new Image(HellWalkingEnemyView.class.getResource( "/HellWalkingEnemyLeft.gif").toExternalForm());
	private static final Image HELL_ENEMY_WALKING_RIGHT = new Image(HellWalkingEnemyView.class.getResource( "/HellWalkingEnemyRight.gif").toExternalForm());

	private Pane layer;
	
	public HellWalkingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, HELL_ENEMY_WALKING_LEFT, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getHellEnemyWalkingLeft() {
		return HELL_ENEMY_WALKING_LEFT;
	}

	public void hellEnemyWalkingLeft() {
    	this.getImageView().setImage(HELL_ENEMY_WALKING_LEFT);
    }
	
	public static Image getHellEnemyWalkingRight() {
		return HELL_ENEMY_WALKING_RIGHT;
	}

	public void hellEnemyWalkingRight() {
    	this.getImageView().setImage(HELL_ENEMY_WALKING_RIGHT);
    }
	
	
}
