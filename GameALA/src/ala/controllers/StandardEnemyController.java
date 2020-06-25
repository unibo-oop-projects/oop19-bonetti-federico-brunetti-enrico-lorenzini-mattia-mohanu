package ala.controllers;

import java.util.List;

import ala.models.StandardEnemyModel;
import ala.views.StandardEnemyView;

/**
 * StandardEnemyController class
 * 
 */
public abstract class StandardEnemyController extends GameObjectAliveController {
	
	//Attributes:
	private StandardEnemyModel standardEnemyModel;
	private StandardEnemyView standardEnemyView;

	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param standardEnemyModel
	 * @param standardEnemyView
	 * 
	 */
	public StandardEnemyController(StandardEnemyModel standardEnemyModel, StandardEnemyView standardEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(standardEnemyModel, standardEnemyView, dynamicObjectsInScene);
		this.standardEnemyModel = standardEnemyModel;
		this.standardEnemyView = standardEnemyView;
	}

	//Getters and setters:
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
	
	/**
	 * make that make StandardEnemyControllers objects die
	 * 
	 */
	public void death() {
		if(!this.standardEnemyModel.isAlive()) {
			if(this.standardEnemyModel.getDeathAnimationCounter() >= 60) {
				this.standardEnemyView.getLayer().getChildren().remove(this.standardEnemyView.getImageView());
			}
			else {
				this.standardEnemyModel.setDeathAnimationCounter(this.standardEnemyModel.getDeathAnimationCounter() + 1);
				this.standardEnemyModel.setDx(0);
				this.standardEnemyModel.setDy(0);
			}
		}
	}
	
	/**
	 * method that make StandardEnemyController get damage
	 * 
	 * @param damage
	 * 		  need to know damage value to decrease from health bar
	 */
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
    	if(!this.standardEnemyModel.isAlive()) {
    		this.standardEnemyView.explode();
    	}
	}
	
}
