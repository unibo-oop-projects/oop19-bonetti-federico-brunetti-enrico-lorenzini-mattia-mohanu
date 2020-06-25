package ala.controllers;

import java.util.List;

import ala.models.LuciferBasicModel;
import ala.views.LuciferBasicView;

/**
 * LuciferBasicController class
 * 
 */
public abstract class LuciferBasicController extends GameObjectAliveController {

	//Attributes:
	private LuciferBasicModel luciferBasicModel;
	private LuciferBasicView luciferBasicView;
	
	//Constructors:
	/**
	 * Contructor
	 * 
	 * @param luciferBasicModel 
	 * @param luciferBasicView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public LuciferBasicController(LuciferBasicModel luciferBasicModel, LuciferBasicView luciferBasicView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferBasicModel, luciferBasicView, dynamicObjectsInScene);
		this.luciferBasicModel = luciferBasicModel;
		this.luciferBasicView = luciferBasicView;
	}

	//Getters and Setters
	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}

	public LuciferBasicView getLuciferBasicView() {
		return luciferBasicView;
	}

	public void setLuciferBasicModel(LuciferBasicModel luciferBasicModel) {
		this.luciferBasicModel = luciferBasicModel;
	}

	public void setLuciferBasicView(LuciferBasicView luciferBasicView) {
		this.luciferBasicView = luciferBasicView;
	}
	
	/**
	 * Update Lucifer's lifepoints
	 * 
	 * @param damage
	 * 		  take trace of damage to decrease it from health bar
	 * 
	 */
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		this.luciferBasicView.getLuciferHealthView().getStatusBar().setWidth(this.luciferBasicView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferBasicModel.getMaxHealth());
    	if(!this.luciferBasicModel.isAlive()) {
    		this.luciferBasicView.explode();
    	}
	}
	
	/**
	 * Update Lucifer's stamina
	 * 
	 */
	public void updateLuciferData() {//Increments charge counters each frames only if they aren't at the max limit.
		if(this.luciferBasicModel.getRangedAttackChargeCounter() < LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferBasicModel.setRangedAttackChargeCounter(this.luciferBasicModel.getRangedAttackChargeCounter()+1);
		}
		if(this.luciferBasicModel.getMeleeAttackChargeCounter() < LuciferBasicModel.getMeleeAttackChargeTime()) {
			this.luciferBasicModel.setMeleeAttackChargeCounter(this.luciferBasicModel.getMeleeAttackChargeCounter()+1);
		}
		if(this.luciferBasicModel.getFinalAttackChargeCounter() < LuciferBasicModel.getFinalAttackChargeTime()) {
			this.luciferBasicModel.setFinalAttackChargeCounter(this.luciferBasicModel.getFinalAttackChargeCounter()+1);
			this.luciferBasicView.getLuciferFinalAttackBarView().getStatusBar().setWidth(this.luciferBasicView.getLuciferFinalAttackBarView().getStatusBar().getWidth()+0.2);
		}
		if(this.luciferBasicModel.getAnimationCounter() < LuciferBasicModel.getAnimationTime()) {
			this.luciferBasicModel.setAnimationCounter(this.luciferBasicModel.getAnimationCounter()+1);
		}
		if(this.luciferBasicView.getLuciferStaminaView().getStatusBar().getWidth() < 60) {
			this.luciferBasicView.getLuciferStaminaView().getStatusBar().setWidth(this.luciferBasicView.getLuciferStaminaView().getStatusBar().getWidth()+1);
		}
		
	}
	
	/**
	 * Exit from level if esc is pressed
	 * 
	 * @param isEscPressed
	 * 		  take trace if ESC is pressed on keyboard
	 */
	public void exitLevel(boolean isEscPressed) {
			if (isEscPressed) {
			luciferBasicModel.setHealth(0);
		}
	}
	
}
