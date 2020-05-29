package ala.controllers;

import java.util.List;

import ala.models.StandardEnemyModel;
import ala.views.StandardEnemyView;

public class StandardEnemyController extends GameObjectAliveController {
	
	private StandardEnemyModel standardEnemyModel;
	private StandardEnemyView standardEnemyView;

	public StandardEnemyController(StandardEnemyModel standardEnemyModel, StandardEnemyView standardEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(standardEnemyModel, standardEnemyView, dynamicObjectsInScene);
		this.standardEnemyModel = standardEnemyModel;
		this.standardEnemyView = standardEnemyView;
	}

	public StandardEnemyModel getStandardEnemyModel() {
		return standardEnemyModel;
	}

	public StandardEnemyView getStandardEnemyView() {
		return standardEnemyView;
	}

	public void setStandardEnemyModel(StandardEnemyModel standardEnemyModel) {
		this.standardEnemyModel = standardEnemyModel;
	}

	public void setStandardEnemyView(StandardEnemyView standardEnemyView) {
		this.standardEnemyView = standardEnemyView;
	}
	

	public void moveEnemy() {
		/*if(!this.standardEnemyModel.isFiring() && !this.standardEnemyModel.isHitting()) {
			if(this.standardEnemyModel.getDx() < 0) {
				this.standardEnemyModel.setCurrentPosition(this.standardEnemyModel.getCurrentPosition() - 1);
				if(this.standardEnemyModel.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
					this.standardEnemyModel.setDx(this.standardEnemyModel.getDx());
				}
			} 
			else if(this.standardEnemyModel.getDx() > 0) {
				this.standardEnemyModel.setCurrentPosition(this.standardEnemyModel.getCurrentPosition() + 1);
				if(this.standardEnemyModel.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
					this.standardEnemyModel.setDx(-this.standardEnemyModel.getDx());
				}
			}
		}*/
		
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
    	if(!this.standardEnemyModel.isAlive()) {
    		this.standardEnemyView.explode();
    	}
	}
	
}
