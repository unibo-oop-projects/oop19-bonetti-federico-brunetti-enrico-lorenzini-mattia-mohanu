package ala.views;

import ala.models.StandardEnemyModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class ParadiseWalkingEnemyView extends StandardEnemyView {
	
	private static final Image ARCHANGEL = new Image(StandardEnemyView.class.getResource( "/Archangel.gif").toExternalForm());
	private static final Image ARCHANGEL_ATTACK = new Image(StandardEnemyView.class.getResource( "/ArchangelAttack.gif").toExternalForm());

	private Pane layer;
	
	public ParadiseWalkingEnemyView(Pane layer, StandardEnemyModel standardEnemyModel) {
		super(layer, ARCHANGEL, standardEnemyModel);
		this.layer = layer;
	}
	
	public static Image getArchangel() {
		return ARCHANGEL;
	}

	public static Image getArchangelAttack() {
		return ARCHANGEL_ATTACK;
	}

	public Pane getLayer() {
		return layer;
	}

	public void setLayer(Pane layer) {
		this.layer = layer;
	}

	public void archangelWalk() {
    	this.getImageView().setImage(ARCHANGEL);
    }
	
	public void archangelAttack() {
    	this.getImageView().setImage(ARCHANGEL_ATTACK);
    }
	
}
