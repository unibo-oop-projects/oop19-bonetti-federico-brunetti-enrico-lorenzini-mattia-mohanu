package ala.controllers;

	/**
	 * the arrow's controller class
	 * 
	 */

import ala.models.ArrowModel;
import ala.views.ArrowView;

public class ArrowController extends DynamicGameObjectController {
	
	/**
	 * Constructor
	 * 
	 * @param arrowModel
	 * @param arrowView
	 * 
	 */
	public ArrowController(ArrowModel arrowModel, ArrowView arrowView) {
		super(arrowModel, arrowView);
	}
}
