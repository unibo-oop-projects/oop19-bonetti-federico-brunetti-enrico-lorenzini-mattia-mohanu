package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class PurgatoryWalkingEnemyView extends StandardEnemyView {

	//Sprite da aggiungere
	private static final Image PURGATORY_ENEMY_WALKING = new Image(PurgatoryWalkingEnemyView.class.getResource( "/HellEnemy1.gif").toExternalForm());
	private static final Image PURGATORY_ENEMY_ATTACK = new Image(PurgatoryWalkingEnemyView.class.getResource( "/HellEnemy1.gif").toExternalForm());

	private Pane layer;
	
	public PurgatoryWalkingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PURGATORY_ENEMY_WALKING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getPurgatoryEnemyWalking() {
		return PURGATORY_ENEMY_WALKING;
	}

	public void purgatoryEnemyWalking() {
    	this.getImageView().setImage(PURGATORY_ENEMY_WALKING);
    }
	
	public static Image getPurgatoryEnemyAttack() {
		return PURGATORY_ENEMY_ATTACK;
	}

	public void purgatoryEnemyAttack() {
    	this.getImageView().setImage(PURGATORY_ENEMY_ATTACK);
    }
}
