package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class PurgatoryShootingEnemyView extends StandardEnemyView {

	//Sprite da aggiungere
	private static final Image PURGATORY_ENEMY_SHOOTING = new Image(PurgatoryShootingEnemyView.class.getResource( "/HellEnemy2.gif").toExternalForm());

	private Pane layer;
	
	public PurgatoryShootingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PURGATORY_ENEMY_SHOOTING, standardEnemyModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}
	
	public static Image getPurgatoryEnemyShooting() {
		return PURGATORY_ENEMY_SHOOTING;
	}

	public void purgatoryEnemyShooting() {
    	this.getImageView().setImage(PURGATORY_ENEMY_SHOOTING);
    }
}
