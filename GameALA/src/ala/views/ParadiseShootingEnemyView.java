package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * ParadiseShootingEnemyView class
 * 
 */
public class ParadiseShootingEnemyView extends StandardEnemyView {
	
	//Attributes:
	private static final Image ANGEL = new Image(StandardEnemyView.class.getResource( "/Angel.gif").toExternalForm());
	private static final Image ANGEL_ATTACK = new Image(StandardEnemyView.class.getResource( "/AngelAttack.gif").toExternalForm());

	private Pane layer;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param standardEnemyModel
	  * 
	  */
	public ParadiseShootingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, ANGEL, standardEnemyModel);
		this.layer = layer;
	}

	//Getters and setters:
	public static Image getAngel() {
		return ANGEL;
	}

	public static Image getAngelAttack() {
		return ANGEL_ATTACK;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}
	
	public void angelWalk() {
    	this.getImageView().setImage(ANGEL);
    }
	
	public void angelAttack() {
    	this.getImageView().setImage(ANGEL_ATTACK);
    }
	
}
