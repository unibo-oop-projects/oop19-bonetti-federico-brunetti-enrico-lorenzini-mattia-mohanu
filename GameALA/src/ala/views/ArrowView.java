package ala.views;

import ala.models.ArrowModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class ArrowView extends DynamicGameObjectView {
	
	private static final Image IMG_ARROW = new Image(ArrowView.class.getResource( "/Arrow.gif").toExternalForm());
	private Pane layer;
	
	public ArrowView(Pane layer, ArrowModel arrowModel) {
		super(layer, IMG_ARROW, arrowModel);
		this.layer = layer;
	}
	
	public static Image getImgArrow() {
		return IMG_ARROW;
    }

	public Pane getArrow() {
    	return this.layer;
    }

}
