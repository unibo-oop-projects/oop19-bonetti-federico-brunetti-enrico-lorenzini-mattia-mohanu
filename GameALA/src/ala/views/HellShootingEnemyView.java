package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellShootingEnemyView extends StandardEnemyView {

	private static final Image HELL_ENEMY_SHOOTING = new Image(HellShootingEnemyView.class.getResource( "/HellEnemy2.gif").toExternalForm());

	private Pane layer;
	
	public HellShootingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, HELL_ENEMY_SHOOTING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}
	
	public static Image getHellEnemyShooting() {
		return HELL_ENEMY_SHOOTING;
	}

	public void hellEnemyShooting() {
    	this.getImageView().setImage(HELL_ENEMY_SHOOTING);
    }
	
}
