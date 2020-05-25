package ala.controllers;

import java.util.List;

import ala.models.HellWalkingMiniBossModel;
import ala.views.HellWalkingMiniBossView;

public class HellWalkingMiniBossController extends HellWalkingEnemyController {

	private HellWalkingMiniBossView hellWalkingMiniBossView;
	
	public HellWalkingMiniBossController(HellWalkingMiniBossModel hellWalkingMiniBossModel, HellWalkingMiniBossView hellWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellWalkingMiniBossModel, hellWalkingMiniBossView, dynamicObjectsInScene);
		this.hellWalkingMiniBossView = hellWalkingMiniBossView;
		this.hellWalkingMiniBossView.hellMiniBossWalking();
	}

	public HellWalkingMiniBossView getHellWalkingMiniBossView() {
		return hellWalkingMiniBossView;
	}

	public void setHellWalkingMiniBossView(HellWalkingMiniBossView hellWalkingMiniBossView) {
		this.hellWalkingMiniBossView = hellWalkingMiniBossView;
	}

}
