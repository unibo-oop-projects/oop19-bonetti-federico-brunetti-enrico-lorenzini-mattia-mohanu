package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class PurgatoryWalkingMiniBossView extends StandardEnemyView {

	private static final Image PURGATORY_MINI_BOSS_WALKING = new Image(HellWalkingMiniBossView.class.getResource( "/HellEnemy4.gif").toExternalForm());

	private Pane layer;
	
	public PurgatoryWalkingMiniBossView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PURGATORY_MINI_BOSS_WALKING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getPurgatoryEnemyWalking() {
		return PURGATORY_MINI_BOSS_WALKING;
	}

	public void purgatoryMiniBossWalking() {
    	this.getImageView().setImage(PURGATORY_MINI_BOSS_WALKING);
    }
}
