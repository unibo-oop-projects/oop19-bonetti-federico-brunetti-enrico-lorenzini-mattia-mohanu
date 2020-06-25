package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * ParadiseShootingMiniBossView class
 * 
 */
public class ParadiseShootingMiniBossView extends StandardEnemyView {

	//Attributes:
	private static final Image PARADISE_MINI_BOSS_SHOOTING = new Image(HellShootingMiniBossView.class.getResource( "/ParadiseShootingMiniBossWalk.gif").toExternalForm());
	private static final Image PARADISE_MINI_BOSS_SHOOTING_ATTACK = new Image(HellShootingMiniBossView.class.getResource( "/ParadiseShootingMiniBossAttack.gif").toExternalForm());

	private Pane layer;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param standardEnemyModel
	  * 
	  */
	public ParadiseShootingMiniBossView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, PARADISE_MINI_BOSS_SHOOTING, standardEnemyModel);
		this.layer = layer;
	}

	//Getters and setters:
	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public static Image getParadiseMiniBossShooting() {
		return PARADISE_MINI_BOSS_SHOOTING;
	}
	
	public static Image getParadiseMiniBossShootingAttack() {
		return PARADISE_MINI_BOSS_SHOOTING_ATTACK;
	}

	public void paradiseMiniBossShooting() {
    	this.getImageView().setImage(PARADISE_MINI_BOSS_SHOOTING);
    }
	
	public void paradiseMiniBossShootingAttack() {
    	this.getImageView().setImage(PARADISE_MINI_BOSS_SHOOTING_ATTACK);
    }
}

