package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellWalkingEnemyView extends StandardEnemyView {

	private static final Image HELL_ENEMY_WALKING = new Image(HellWalkingEnemyView.class.getResource( "/HellEnemy1.gif").toExternalForm());
	private static final Image HELL_ENEMY_ATTACK = new Image(HellWalkingEnemyView.class.getResource( "/HellEnemy1.gif").toExternalForm());

	private Pane layer;
	
	public HellWalkingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, HELL_ENEMY_WALKING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getHellEnemyWalking() {
		return HELL_ENEMY_WALKING;
	}

	public void hellEnemyWalking() {
    	this.getImageView().setImage(HELL_ENEMY_WALKING);
    }
	
	public static Image getHellEnemyAttack() {
		return HELL_ENEMY_ATTACK;
	}

	public void hellEnemyAttack() {
    	this.getImageView().setImage(HELL_ENEMY_ATTACK);
    }
}
