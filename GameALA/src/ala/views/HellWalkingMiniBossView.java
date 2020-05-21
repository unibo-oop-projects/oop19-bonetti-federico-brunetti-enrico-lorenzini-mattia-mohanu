package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellWalkingMiniBossView extends StandardEnemyView {

	private static final Image HELL_MINI_BOSS_WALKING = new Image(HellWalkingMiniBossView.class.getResource( "/HellEnemy4.gif").toExternalForm());

	private Pane layer;
	
	public HellWalkingMiniBossView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, HELL_MINI_BOSS_WALKING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getHellEnemyWalking() {
		return HELL_MINI_BOSS_WALKING;
	}

	public void hellMiniBossWalking() {
    	this.getImageView().setImage(HELL_MINI_BOSS_WALKING);
    }
}
