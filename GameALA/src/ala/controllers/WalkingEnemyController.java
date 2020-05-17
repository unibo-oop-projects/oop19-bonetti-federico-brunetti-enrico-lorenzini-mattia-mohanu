package ala.controllers;

import java.util.List;

import ala.models.WalkingEnemyModel;
import ala.views.StandardEnemyView;

public class WalkingEnemyController extends StandardEnemyController {
	
	private StandardEnemyView standardEnemyView;
		
	public WalkingEnemyController(WalkingEnemyModel walkingEnemyModel, StandardEnemyView standardEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(walkingEnemyModel, standardEnemyView, dynamicObjectsInScene);
		this.standardEnemyView = standardEnemyView;
		this.standardEnemyView.archangelWalk();
	}
}
