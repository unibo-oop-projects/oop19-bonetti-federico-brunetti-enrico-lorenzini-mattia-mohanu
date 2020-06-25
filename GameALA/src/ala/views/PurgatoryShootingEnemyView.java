package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * PurgatoryShootingEnemyView class
 * 
 */
public class PurgatoryShootingEnemyView extends StandardEnemyView {

	//Attributes:
	private static final Image PURGATORY_ENEMY_SHOOTING_LEFT = new Image(PurgatoryShootingEnemyView.class.getResource( "/PurgatoryShootingEnemyLeft.gif").toExternalForm());
	private static final Image PURGATORY_ENEMY_SHOOTING_RIGHT = new Image(PurgatoryShootingEnemyView.class.getResource( "/PurgatoryShootingEnemyRight.gif").toExternalForm());

	private Pane layer;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param standardEnemyModel
	  * 
	  */
	public PurgatoryShootingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PURGATORY_ENEMY_SHOOTING_LEFT, standardEnemyModel);
		this.layer = layer;
	}

	//Getters and setters:
	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}
	
	public static Image getPurgatoryEnemyShootingLeft() {
		return PURGATORY_ENEMY_SHOOTING_LEFT;
	}

	public void purgatoryEnemyShootingLeft() {
    	this.getImageView().setImage(PURGATORY_ENEMY_SHOOTING_LEFT);
    }
	
	public static Image getPurgatoryEnemyShootingRight() {
		return PURGATORY_ENEMY_SHOOTING_RIGHT;
	}

	public void purgatoryEnemyShootingRight() {
    	this.getImageView().setImage(PURGATORY_ENEMY_SHOOTING_RIGHT);
    }
}
