package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class PurgatoryShootingMiniBossView extends StandardEnemyView {

	private static final Image PURGATORY_MINI_BOSS_SHOOTING = new Image(HellShootingMiniBossView.class.getResource( "/HellEnemy3.gif").toExternalForm());

	private Pane layer;
	
	public PurgatoryShootingMiniBossView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PURGATORY_MINI_BOSS_SHOOTING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getPurgatoryMiniBossShooting() {
		return PURGATORY_MINI_BOSS_SHOOTING;
	}

	public void purgatoryMiniBossShooting() {
    	this.getImageView().setImage(PURGATORY_MINI_BOSS_SHOOTING);
    }
}
