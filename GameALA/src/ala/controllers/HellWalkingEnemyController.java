package ala.controllers;

import java.util.List;

import ala.models.HellWalkingEnemyModel;
import ala.models.HellWalkingMiniBossModel;
import ala.models.StandardEnemyModel;
import ala.views.HellWalkingEnemyView;
import ala.views.HellWalkingMiniBossView;

public class HellWalkingEnemyController extends StandardEnemyController {

	private HellWalkingEnemyModel hellWalkingEnemyModel;
	private HellWalkingEnemyView hellWalkingEnemyView;
	
	public HellWalkingEnemyController(HellWalkingEnemyModel hellWalkingEnemyModel, HellWalkingEnemyView hellWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellWalkingEnemyModel, hellWalkingEnemyView, dynamicObjectsInScene);
		this.hellWalkingEnemyModel = hellWalkingEnemyModel;
		this.hellWalkingEnemyView = hellWalkingEnemyView;
		this.hellWalkingEnemyView.hellEnemyWalkingRight();
	}
	
	public HellWalkingEnemyController(HellWalkingMiniBossModel hellWalkingMiniBossModel, HellWalkingMiniBossView hellWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellWalkingMiniBossModel, hellWalkingMiniBossView, dynamicObjectsInScene);
	}
	
	public void moveEnemy() {
		if(this.hellWalkingEnemyModel.isAlive()) {
			if(this.hellWalkingEnemyModel.getDx() < 0) {
				this.hellWalkingEnemyModel.setCurrentPosition(this.hellWalkingEnemyModel.getCurrentPosition() - 1);
				if(this.hellWalkingEnemyModel.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
					this.hellWalkingEnemyModel.setDx(-this.hellWalkingEnemyModel.getDx());
					this.hellWalkingEnemyView.hellEnemyWalkingRight();
				}
			} 
			else if(this.hellWalkingEnemyModel.getDx() > 0) {
				this.hellWalkingEnemyModel.setCurrentPosition(this.hellWalkingEnemyModel.getCurrentPosition() + 1);
				if(this.hellWalkingEnemyModel.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
					this.hellWalkingEnemyModel.setDx(-this.hellWalkingEnemyModel.getDx());
					this.hellWalkingEnemyView.hellEnemyWalkingLeft();
				}
			}
		}
	}

	public HellWalkingEnemyView getHellWalkingEnemyView() {
		return hellWalkingEnemyView;
	}

	public void setHellWalkingEnemyView(HellWalkingEnemyView hellWalkingEnemyView) {
		this.hellWalkingEnemyView = hellWalkingEnemyView;
	}

	public HellWalkingEnemyModel getHellWalkingEnemyModel() {
		return hellWalkingEnemyModel;
	}

	public void setHellWalkingEnemyModel(HellWalkingEnemyModel hellWalkingEnemyModel) {
		this.hellWalkingEnemyModel = hellWalkingEnemyModel;
	}
	
}

