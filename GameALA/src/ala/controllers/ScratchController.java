package ala.controllers;

import ala.models.ScratchModel;
import ala.views.ScratchView;

/**
 * ScratchController class
 * 
 */
public class ScratchController extends DynamicGameObjectController {
	//Attributes:
	private ScratchModel scratchModel;
	private ScratchView scratchView;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param scratchModel
	 * @param scratchView
	 * 
	 */
	public ScratchController(ScratchModel scratchModel, ScratchView scratchView) {
		super(scratchModel, scratchView);
		this.scratchModel = scratchModel;
		this.scratchView = scratchView;
	}

	//Getter 'n Setter
	public ScratchModel getScratchModel() {
		return scratchModel;
	}

	public ScratchView getScratchView() {
		return scratchView;
	}

}
