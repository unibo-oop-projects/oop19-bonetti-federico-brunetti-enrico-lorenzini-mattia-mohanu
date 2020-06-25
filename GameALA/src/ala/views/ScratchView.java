package ala.views;

import ala.models.FireBallModel;
import ala.models.ScratchModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

/**
 * ScratchView class
 * 
 */
public class ScratchView extends DynamicGameObjectView {
	//Attributes:
	private static final Image IMG_SCRATCH = new Image(FireBallModel.class.getResource( "/scratch.gif").toExternalForm());
	private ScratchModel scratchModel;

	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param layer
	  * @param scratchModel
	  * 
	  */
	public ScratchView(Pane layer, ScratchModel scratchModel) {
		super(layer, IMG_SCRATCH, scratchModel);
		this.scratchModel = scratchModel;
	}

	//Getters and setters:
	public ScratchModel getScratchModel() {
		return scratchModel;
	}
}
