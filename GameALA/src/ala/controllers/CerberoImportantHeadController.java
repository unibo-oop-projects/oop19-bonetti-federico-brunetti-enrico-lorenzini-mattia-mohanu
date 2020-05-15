package ala.controllers;

import java.util.List;

import ala.models.CerberoImportantHeadModel;
import ala.views.CerberoBodyPartView;

public class CerberoImportantHeadController extends GameObjectAliveController{
	//Attributes:
	private CerberoImportantHeadModel importantHeadModel;
	private CerberoBodyPartView importantHeadView;
	
	//Contructor:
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
