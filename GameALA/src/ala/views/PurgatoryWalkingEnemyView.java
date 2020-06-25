package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * PurgatoryWalkingEnemyView class
 * 
 */
public class PurgatoryWalkingEnemyView extends StandardEnemyView {

	//Attributes:
	private static final Image PURGATORY_ENEMY_WALKING_LEFT = new Image(PurgatoryWalkingEnemyView.class.getResource( "/PurgatoryWalkingEnemyLeft.gif").toExternalForm());
	private static final Image PURGATORY_ENEMY_WALKING_RIGHT = new Image(PurgatoryWalkingEnemyView.class.getResource( "/PurgatoryWalkingEnemyRight.gif").toExternalForm());

	private Pane layer;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param standardEnemyModel
	  * 
	  */
	public PurgatoryWalkingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PURGATORY_ENEMY_WALKING_LEFT, standardEnemyModel);
		this.layer = layer;
	}

	//Getters and setters:
	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getPurgatoryEnemyWalkingLeft() {
		return PURGATORY_ENEMY_WALKING_LEFT;
	}

	public void purgatoryEnemyWalkingLeft() {
    	this.getImageView().setImage(PURGATORY_ENEMY_WALKING_LEFT);
    }
	public static Image getPurgatoryEnemyWalkingRight() {
		return PURGATORY_ENEMY_WALKING_RIGHT;
	}

	public void purgatoryEnemyWalkingRight() {
    	this.getImageView().setImage(PURGATORY_ENEMY_WALKING_RIGHT);
    }
	
}
