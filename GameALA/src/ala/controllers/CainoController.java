package ala.controllers;

import java.util.List;

import ala.models.CainoModel;
import ala.views.CainoView;

public class CainoController extends GameObjectAliveController{
	private CainoModel cainoModel;
	private CainoView cainoView;
	private MoonController moonController;
	
	public CainoController(CainoModel cainoModel, CainoView cainoView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(cainoModel, cainoView.getCainoVisualEntity(), dynamicObjectsInScene);
		this.cainoModel = cainoModel;
		this.cainoView = cainoView;
		
		this.moonController = new MoonController(cainoModel.getMoonModel(), cainoView.getMoonView());
	}

	public MoonController getMoonController() {
		return moonController;
	}

	public CainoView getCainoView() {
		return cainoView;
	}

	public CainoModel getCainoModel() {
		return cainoModel;
	}
}
