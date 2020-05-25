package ala.controllers;

import java.util.List;

import ala.models.ParadiseWalkingMiniBossModel;
import ala.views.ParadiseWalkingMiniBossView;

public class ParadiseWalkingMiniBossController extends ParadiseWalkingEnemyController {

private ParadiseWalkingMiniBossView paradiseWalkingMiniBossView;
	
	public ParadiseWalkingMiniBossController(ParadiseWalkingMiniBossModel paradiseWalkingMiniBossModel, ParadiseWalkingMiniBossView paradiseWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseWalkingMiniBossModel, paradiseWalkingMiniBossView, dynamicObjectsInScene);
		this.paradiseWalkingMiniBossView = paradiseWalkingMiniBossView;
		this.paradiseWalkingMiniBossView.paradiseMiniBossWalking();
	}

	public ParadiseWalkingMiniBossView getParadiseWalkingMiniBossView() {
		return paradiseWalkingMiniBossView;
	}

	public void setParadiseWalkingMiniBossView(ParadiseWalkingMiniBossView paradiseWalkingMiniBossView) {
		this.paradiseWalkingMiniBossView = paradiseWalkingMiniBossView;
	}
	
	public void walkingEnemyAttack() {
		if(this.isAttack()) {
			if(this.getCounter() == 0) {
				this.paradiseWalkingMiniBossView.paradiseMiniBossAttack();
			}
			this.setCounter(this.getCounter() + 1);
			if(this.getCounter() == 60) {
				this.setAttack(false);
				this.setCounter(0);
				this.paradiseWalkingMiniBossView.paradiseMiniBossWalking();
			}
		}
	}
	
}

