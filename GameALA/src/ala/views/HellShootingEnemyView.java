package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * HellShootingEnemyView class
 * 
 */
public class HellShootingEnemyView extends StandardEnemyView {

	//Attributes:
	private static final Image HELL_ENEMY_SHOOTING_LEFT = new Image(HellShootingEnemyView.class.getResource( "/HellShootingEnemyLeft.gif").toExternalForm());
	private static final Image HELL_ENEMY_SHOOTING_RIGHT = new Image(HellShootingEnemyView.class.getResource( "/HellShootingEnemyRight.gif").toExternalForm());

	private Pane layer;
	
	//Constructors:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param standardEnemyModel
	  * 
	  */
	public HellShootingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, HELL_ENEMY_SHOOTING_LEFT, standardEnemyModel);
		this.layer = layer;
	}

	//Getters and setters
	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}
	
	public static Image getHellEnemyShootingLeft() {
		return HELL_ENEMY_SHOOTING_LEFT;
	}

	public void hellEnemyShootingLeft() {
    	this.getImageView().setImage(HELL_ENEMY_SHOOTING_LEFT);
    }
	
	public static Image getHellEnemyShootingRight() {
		return HELL_ENEMY_SHOOTING_RIGHT;
	}

	public void hellEnemyShootingRight() {
    	this.getImageView().setImage(HELL_ENEMY_SHOOTING_RIGHT);
    }
	
}
