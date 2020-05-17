package ala.controllers;

import java.util.List;

import ala.models.LuciferBasicModel;
import ala.views.LuciferBasicView;

public class LuciferBasicController extends GameObjectAliveController {

	//Attributes:
	private LuciferBasicModel luciferBasicModel;
	private LuciferBasicView luciferView;
	
	//Constructors:
	public LuciferBasicController(LuciferBasicModel luciferBasicModel, LuciferBasicView luciferView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferBasicModel, luciferView, dynamicObjectsInScene);
		this.luciferBasicModel = luciferBasicModel;
		this.luciferView = luciferView;
	}

	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}

	public LuciferBasicView getLuciferView() {
		return luciferView;
	}

	public void setLuciferBasicModel(LuciferBasicModel luciferBasicModel) {
		this.luciferBasicModel = luciferBasicModel;
	}

	public void setLuciferView(LuciferBasicView luciferView) {
		this.luciferView = luciferView;
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		this.luciferView.getLuciferHealthView().getStatusBar().setWidth(this.luciferView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferBasicModel.getMaxHealth());
    	if(!this.luciferBasicModel.isAlive()) {
    		this.luciferView.explode();
    	}
	}
	
	public void updateLuciferData() {//Increments charge counters each frames
		this.luciferBasicModel.setRangedAttackChargeCounter(this.luciferBasicModel.getRangedAttackChargeCounter()+1);
		this.luciferBasicModel.setFinalAttackChargeCounter(this.luciferBasicModel.getFinalAttackChargeCounter()+1);
		this.luciferBasicModel.setAnimationCounter(this.luciferBasicModel.getAnimationCounter()+1);
		if(this.luciferView.getLuciferStaminaView().getStatusBar().getWidth() <= 60) {
			this.luciferView.getLuciferStaminaView().getStatusBar().setWidth(this.luciferView.getLuciferStaminaView().getStatusBar().getWidth()+1);
		}
	}
}
