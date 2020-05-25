package ala.controllers;

import java.util.List;

import ala.models.DrawHellBossModel;
import ala.views.DrawHellBossView;

public class DrawHellBossController {

	//Attributes:
	private CerberoController cerberoController;
	
	public DrawHellBossController(DrawHellBossModel drawHellBossModel, DrawHellBossView drawHellBossView, List<DynamicGameObjectController> dynamicObjectsInScene, CerberoController cerberoController) {
		this.cerberoController = cerberoController;//Get the reference.
		
		this.cerberoController = new CerberoController(drawHellBossModel.getCerberoModel(), drawHellBossView.getCerberoView(), dynamicObjectsInScene);
		
		dynamicObjectsInScene.add(this.cerberoController.getFireBallController());
		dynamicObjectsInScene.add(this.cerberoController.getFireRainController().getFireBallControllerA());
		dynamicObjectsInScene.add(this.cerberoController.getFireRainController().getFireBallControllerB());
		dynamicObjectsInScene.add(this.cerberoController.getFireRainController().getFireBallControllerC());
	}
}
