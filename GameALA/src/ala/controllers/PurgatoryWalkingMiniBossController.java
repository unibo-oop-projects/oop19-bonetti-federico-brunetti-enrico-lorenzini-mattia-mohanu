package ala.controllers;

import java.util.List;

import ala.models.PurgatoryWalkingMiniBossModel;
import ala.models.StandardEnemyModel;
import ala.views.PurgatoryWalkingMiniBossView;

public class PurgatoryWalkingMiniBossController extends PurgatoryWalkingEnemyController {

	private PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel;
	private PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView;
	
	public PurgatoryWalkingMiniBossController(PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel, PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingMiniBossModel, purgatoryWalkingMiniBossView, dynamicObjectsInScene);
		this.purgatoryWalkingMiniBossModel = purgatoryWalkingMiniBossModel;
		this.purgatoryWalkingMiniBossView = purgatoryWalkingMiniBossView;
		this.purgatoryWalkingMiniBossView.purgatoryMiniBossWalkingRight();
	}

	public PurgatoryWalkingMiniBossView getPurgatoryWalkingMiniBossView() {
		return purgatoryWalkingMiniBossView;
	}

	public void setPurgatoryWalkingMiniBossView(PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView) {
		this.purgatoryWalkingMiniBossView = purgatoryWalkingMiniBossView;
	}
	
	public void moveEnemy() {
		if(this.purgatoryWalkingMiniBossModel.isAlive()) {
			if(this.purgatoryWalkingMiniBossModel.getDx() < 0) {
				this.purgatoryWalkingMiniBossModel.setCurrentPosition(this.purgatoryWalkingMiniBossModel.getCurrentPosition() - 1);
				if(this.purgatoryWalkingMiniBossModel.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
					this.purgatoryWalkingMiniBossModel.setDx(-this.purgatoryWalkingMiniBossModel.getDx());
					this.purgatoryWalkingMiniBossView.purgatoryMiniBossWalkingRight();
				}
			} 
			else if(this.purgatoryWalkingMiniBossModel.getDx() > 0) {
				this.purgatoryWalkingMiniBossModel.setCurrentPosition(this.purgatoryWalkingMiniBossModel.getCurrentPosition() + 1);
				if(this.purgatoryWalkingMiniBossModel.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
					this.purgatoryWalkingMiniBossModel.setDx(-this.purgatoryWalkingMiniBossModel.getDx());
					this.purgatoryWalkingMiniBossView.purgatoryMiniBossWalkingLeft();
				}
			}
		}
	}
	
}
