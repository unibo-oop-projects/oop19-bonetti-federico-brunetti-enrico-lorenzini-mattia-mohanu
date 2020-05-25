package ala.controllers;

import java.util.List;

import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import ala.views.PurgatoryWalkingEnemyView;
import ala.views.PurgatoryWalkingMiniBossView;

public class PurgatoryWalkingEnemyController extends StandardEnemyController {

	private PurgatoryWalkingEnemyView purgatoryWalkingEnemyView;
		
	public PurgatoryWalkingEnemyController(PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel, PurgatoryWalkingEnemyView purgatoryWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingEnemyModel, purgatoryWalkingEnemyView, dynamicObjectsInScene);
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
		this.purgatoryWalkingEnemyView.purgatoryEnemyWalking();
	}
	
	public PurgatoryWalkingEnemyController(PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel, PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingMiniBossModel, purgatoryWalkingMiniBossView, dynamicObjectsInScene);
	}

	public PurgatoryWalkingEnemyView getPurgatoryWalkingEnemyView() {
		return purgatoryWalkingEnemyView;
	}

	public void setPurgatoryWalkingEnemyView(PurgatoryWalkingEnemyView purgatoryWalkingEnemyView) {
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
	}
	
}

