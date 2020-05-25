package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.LuciferBasicModel;
import ala.views.FireBallView;
import ala.views.LuciferFlyView;

public class LuciferFlyController extends LuciferBasicController {
	
	//attributes:
	private LuciferBasicModel luciferBasicModel;
	private LuciferFlyView luciferFlyView;
	
	//Constructor:
	public LuciferFlyController(LuciferBasicModel luciferBasicModel, LuciferFlyView luciferFlyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferBasicModel, luciferFlyView, dynamicObjectsInScene);
		this.luciferBasicModel = luciferBasicModel;
		this.luciferFlyView = luciferFlyView;
	}
	
	//Getters&Setters:
	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}

	public void setLuciferBasicModel(LuciferBasicModel luciferBasicModel) {
		this.luciferBasicModel = luciferBasicModel;
	}

	public LuciferFlyView getLuciferFlyView() {
		return luciferFlyView;
	}

	public void setLuciferFlyView(LuciferFlyView luciferFlyView) {
		this.luciferFlyView = luciferFlyView;
	}

	//Getters&Setters:
	public void luciferMoveFly(boolean isLeftPressed, boolean isRightPressed) {
		if(luciferBasicModel.isAlive()) {
			if(isLeftPressed && !isRightPressed && !luciferBasicModel.checkBounds(isLeftPressed, isRightPressed)) {
				this.luciferBasicModel.setDx(-this.luciferBasicModel.getLuciferSpeed());
			} else if(!isLeftPressed && isRightPressed && !luciferBasicModel.checkBounds(isLeftPressed, isRightPressed)) {
				this.luciferBasicModel.setDx(this.luciferBasicModel.getLuciferSpeed());
			} else if(!isLeftPressed && !isRightPressed) {
				this.luciferBasicModel.setDx(0);
			}
			if(this.luciferBasicModel.getAnimationCounter() >= LuciferBasicModel.getAnimationTime()) {
				this.luciferFlyView.setImgLuciferFly();
			}
		}else {
			luciferBasicModel.setDx(0);
			luciferBasicModel.setDy(0);
		}
	}
	
	

	public void luciferAttackFly(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed) {
		if(isMeleeAttackPressed) {
			this.luciferFlyView.setImgLuciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferBasicModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferFlyView.setImgLuciferFlyFireball();
			this.luciferBasicModel.setRangedAttackChargeCounter(0);
			this.luciferBasicModel.setAnimationCounter(0);
    		FireBallModel newFireBallModel = new FireBallModel(luciferFlyView.getImageView().getLayoutX() + luciferFlyView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferFlyView.getImageView().getLayoutY(), 90, this.luciferBasicModel.getType(), 0, -LuciferBasicModel.getRangedAttackSpeed(), LuciferBasicModel.getRangedAttackDamage());
			FireBallView newFireBallView = new FireBallView(luciferFlyView.getLayer(), newFireBallModel);
		    this.addNewObjectInScene(new FireBallController(newFireBallModel, newFireBallView));
		    luciferBasicModel.setRangedAttackChargeCounter(0);
		 	luciferBasicModel.setAnimationCounter(0);
		    luciferFlyView.getLuciferStaminaView().getStatusBar().setWidth(0);
		} else if(isFinalAttackPressed) {
			//To implement
		}
	}
	
}
