package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellShootingMiniBossView extends StandardEnemyView {

	private static final Image HELL_MINI_BOSS_SHOOTING = new Image(HellShootingMiniBossView.class.getResource( "/HellEnemy3.gif").toExternalForm());

	private Pane layer;
	
	public HellShootingMiniBossView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, HELL_MINI_BOSS_SHOOTING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getHellMiniBossShooting() {
		return HELL_MINI_BOSS_SHOOTING;
	}

	public void hellMiniBossShooting() {
    	this.getImageView().setImage(HELL_MINI_BOSS_SHOOTING);
    }
}
