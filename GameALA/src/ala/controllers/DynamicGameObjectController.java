package ala.controllers;

import ala.models.DynamicGameObjectModel;
import ala.views.DynamicGameObjectView;

/**
 * Dynamic Game Object controller class
 * 
 */
public class DynamicGameObjectController extends GameObjectController {

	//Attributes:
	private DynamicGameObjectModel dynamicGameObjectModel;
	private DynamicGameObjectView dynamicGameObjectView;

	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param dynamicGameObjectModel
	 * @param dynamicGameObjectView
	 * 
	 */
	public DynamicGameObjectController(DynamicGameObjectModel dynamicGameObjectModel, DynamicGameObjectView dynamicGameObjectView) {
		super(dynamicGameObjectModel, dynamicGameObjectView);
		
		this.dynamicGameObjectModel = dynamicGameObjectModel;
		this.dynamicGameObjectView = dynamicGameObjectView;
	}

	//Getters&Setters:
	public DynamicGameObjectModel getDynamicGameObjectModel() {
		return dynamicGameObjectModel;
	}

	public void setDynamicGameObjectModel(DynamicGameObjectModel dynamicGameObjectModel) {
		this.dynamicGameObjectModel = dynamicGameObjectModel;
	}

	public DynamicGameObjectView getDynamicGameObjectView() {
		return dynamicGameObjectView;
	}

	public void setDynamicGameObjectView(DynamicGameObjectView dynamicGameObjectView) {
		this.dynamicGameObjectView = dynamicGameObjectView;
	}
}
