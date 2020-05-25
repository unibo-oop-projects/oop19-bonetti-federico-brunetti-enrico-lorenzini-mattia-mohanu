package ala.controllers;

import java.util.List;

import ala.models.DrawParadiseBossModel;
import ala.views.DrawParadiseBossView;

public class DrawParadiseBossController {

	//Attributes:
	private MicheleController micheleController;
	
	private DrawParadiseBossModel drawParadiseBossModel;
	private DrawParadiseBossView drawParadiseBossView;
	
	public DrawParadiseBossController(DrawParadiseBossModel drawParadiseBossModel, DrawParadiseBossView drawParadiseBossView, List<DynamicGameObjectController> dynamicObjectsInScene, MicheleController micheleController) {
		this.micheleController = micheleController;
		
		this.micheleController = new MicheleController(drawParadiseBossModel.getMicheleModel(), drawParadiseBossView.getMicheleView(), dynamicObjectsInScene);
		dynamicObjectsInScene.add(micheleController.getFireBallController());
	}

	//Getters:
	public MicheleController getMicheleController() {
		return micheleController;
	}

	public DrawParadiseBossModel getDrawParadiseBossModel() {
		return drawParadiseBossModel;
	}

	public DrawParadiseBossView getDrawParadiseBossView() {
		return drawParadiseBossView;
	}
}
