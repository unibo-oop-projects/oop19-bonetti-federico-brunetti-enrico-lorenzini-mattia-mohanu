package ala.views;

import ala.models.GameObjectAliveModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class StandardEnemyView extends GameObjectAliveView {
	
	private static final Image ARCHANGEL = new Image(StandardEnemyView.class.getResource( "/Archangel.gif").toExternalForm());
	private static final Image ARCHANGEL_ATTACK = new Image(StandardEnemyView.class.getResource( "/ArchangelAttack.gif").toExternalForm());
	private static final Image ANGEL = new Image(StandardEnemyView.class.getResource( "/Angel.gif").toExternalForm());
	private static final Image ANGEL_ATTACK = new Image(StandardEnemyView.class.getResource( "/AngelAttack.gif").toExternalForm());

	private Pane layer;
	
	public StandardEnemyView(Pane layer, GameObjectAliveModel gameObjectAliveModel) {
		super(layer, ARCHANGEL, gameObjectAliveModel);
		this.layer = layer;
	}

	public Pane getLayer() {
		return layer;
	}
	
	public void archangelWalk() {
    	this.getImageView().setImage(ARCHANGEL);
    }
	
	public void archangelAttack() {
    	this.getImageView().setImage(ARCHANGEL_ATTACK);
    }
	
	public void angelWalk() {
    	this.getImageView().setImage(ANGEL);
    }
	
	public void angelAttack() {
    	this.getImageView().setImage(ANGEL_ATTACK);
    }
    
    public static Image getArchangelWalk() {
		return ARCHANGEL;
	}
    
    public static Image getArchangelAttack() {
		return ARCHANGEL;
	}
    
    public static Image getAngelWalk() {
		return ARCHANGEL;
	}
    
    public static Image getAngelAttack() {
		return ARCHANGEL;
	}
}

