package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class ParadiseWalkingMiniBossView extends StandardEnemyView {

	private static final Image PARADISE_MINI_BOSS_WALKING = new Image(HellWalkingMiniBossView.class.getResource( "/HellEnemy4.gif").toExternalForm());

	private Pane layer;
	
	public ParadiseWalkingMiniBossView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PARADISE_MINI_BOSS_WALKING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getparadiseEnemyWalking() {
		return PARADISE_MINI_BOSS_WALKING;
	}

	public void hellMiniBossWalking() {
    	this.getImageView().setImage(PARADISE_MINI_BOSS_WALKING);
    }
}
