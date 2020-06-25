package ala.controllers;

import java.util.List;

import ala.models.CerberoImportantHeadModel;
import ala.views.CerberoBodyPartView;

/**
 * Cerbero's important Head controller class
 * 
 */
public class CerberoImportantHeadController extends GameObjectAliveController{
	//Attributes:
	private CerberoImportantHeadModel importantHeadModel;
	private CerberoBodyPartView importantHeadView;
	
	//Contructor:
	/**
	 * Constructor
	 * 
	 * @param importantHeadModel
	 * @param importantHeadView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public CerberoImportantHeadController(CerberoImportantHeadModel importantHeadModel,
			CerberoBodyPartView importantHeadView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(importantHeadModel, importantHeadView, dynamicObjectsInScene);
		this.importantHeadModel = importantHeadModel;
		this.importantHeadView = importantHeadView;
	}

	//Getters 'n Setters:
	public CerberoImportantHeadModel getImportantHeadModel() {
		return importantHeadModel;
	}

	public CerberoBodyPartView getImportantHeadView() {
		return importantHeadView;
	}
}
