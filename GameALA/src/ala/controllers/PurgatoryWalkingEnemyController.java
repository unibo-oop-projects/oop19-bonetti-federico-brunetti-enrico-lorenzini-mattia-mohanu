package ala.controllers;

import java.util.List;

import ala.models.PurgatoryWalkingEnemyModel;
import ala.views.PurgatoryWalkingEnemyView;

public class PurgatoryWalkingEnemyController extends StandardEnemyController {

	private PurgatoryWalkingEnemyView purgatoryWalkingEnemyView;
		
	public PurgatoryWalkingEnemyController(PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel, PurgatoryWalkingEnemyView purgatoryWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingEnemyModel, purgatoryWalkingEnemyView, dynamicObjectsInScene);
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
		this.purgatoryWalkingEnemyView.purgatoryEnemyWalking();
	}

	public PurgatoryWalkingEnemyView getPurgatoryWalkingEnemyView() {
		return purgatoryWalkingEnemyView;
	}

	public void setPurgatoryWalkingEnemyView(PurgatoryWalkingEnemyView purgatoryWalkingEnemyView) {
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
	}
	
}
