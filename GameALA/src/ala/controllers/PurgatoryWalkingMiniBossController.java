package ala.controllers;

import java.util.List;

import ala.models.PurgatoryWalkingMiniBossModel;
import ala.views.PurgatoryWalkingMiniBossView;

public class PurgatoryWalkingMiniBossController extends PurgatoryWalkingEnemyController {

private PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView;
	
	public PurgatoryWalkingMiniBossController(PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel, PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingMiniBossModel, purgatoryWalkingMiniBossView, dynamicObjectsInScene);
		this.purgatoryWalkingMiniBossView = purgatoryWalkingMiniBossView;
		this.purgatoryWalkingMiniBossView.purgatoryMiniBossWalking();
	}

	public PurgatoryWalkingMiniBossView getPurgatoryWalkingMiniBossView() {
		return purgatoryWalkingMiniBossView;
	}

	public void setPurgatoryWalkingMiniBossView(PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView) {
		this.purgatoryWalkingMiniBossView = purgatoryWalkingMiniBossView;
	}
	
}
