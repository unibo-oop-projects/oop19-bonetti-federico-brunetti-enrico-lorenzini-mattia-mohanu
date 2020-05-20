package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.LuciferBasicModel;
import ala.views.FireBallView;
import ala.views.LuciferBasicView;

public class LuciferFlyController extends LuciferBasicController {
	
	//attributes:
	private LuciferBasicModel luciferBasicModel;
	private LuciferBasicView luciferBasicView;
	
	//Constructor:
	public LuciferFlyController(LuciferBasicModel luciferBasicModel, LuciferBasicView luciferBasicView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferBasicModel, luciferBasicView, dynamicObjectsInScene);
		this.luciferBasicModel = luciferBasicModel;
		this.luciferBasicView = luciferBasicView;
	}
	
	//Getters&Setters:
	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}

	public void setLuciferBasicModel(LuciferBasicModel luciferBasicModel) {
		this.luciferBasicModel = luciferBasicModel;
	}

	public LuciferBasicView getLuciferBasicView() {
		return luciferBasicView;
	}

	public void setLuciferBasicView(LuciferBasicView luciferBasicView) {
		this.luciferBasicView = luciferBasicView;
	}

	//Getters&Setters:
	public void luciferMoveFly(boolean isLeftPressed, boolean isRightPressed) {
		if(isLeftPressed && !isRightPressed) {
			this.luciferBasicModel.setDx(-this.luciferBasicModel.getLuciferSpeed());
		} else if(!isLeftPressed && isRightPressed) {
			this.luciferBasicModel.setDx(this.luciferBasicModel.getLuciferSpeed());
		} else if(!isLeftPressed && !isRightPressed) {
			this.luciferBasicModel.setDx(0);
		}
		if(this.luciferBasicModel.getAnimationCounter() >= LuciferBasicModel.getAnimationTime()) {
			this.luciferBasicView.luciferFly();
		}
	}
	
	

	public void luciferAttackFly(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed) {
		if(isMeleeAttackPressed) {
			this.luciferBasicView.luciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferBasicModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferBasicView.luciferFlyFireball();
			this.luciferBasicModel.setRangedAttackChargeCounter(0);
			this.luciferBasicView.luciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferBasicModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferBasicView.luciferFlyFireball();
			this.luciferBasicModel.setRangedAttackChargeCounter(0);
			this.luciferBasicModel.setAnimationCounter(0);
    		FireBallModel newFireBallModel = new FireBallModel(luciferBasicView.getImageView().getLayoutX() + luciferBasicView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferBasicView.getImageView().getLayoutY(), 90, 0, -LuciferBasicModel.getRangedAttackSpeed(), LuciferBasicModel.getRangedAttackDamage());
			FireBallView newFireBallView = new FireBallView(luciferBasicView.getLayer(), newFireBallModel);
		    this.addNewObjectInScene(new FireBallController(newFireBallModel, newFireBallView));
		} else if(isFinalAttackPressed) {
			//To implement
		}
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		this.luciferBasicView.getLuciferHealthView().getStatusBar().setWidth(this.luciferBasicView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferBasicModel.getMaxHealth());
    } 

}
