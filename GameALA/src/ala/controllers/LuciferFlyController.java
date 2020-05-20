package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.LuciferBasicModel;
import ala.models.LuciferFlyModel;
import ala.views.FireBallView;
import ala.views.LuciferBasicView;

public class LuciferFlyController extends LuciferBasicController {
	
	private LuciferFlyModel luciferFlyModel;
	private LuciferBasicView luciferView;
	
	public LuciferFlyController(LuciferFlyModel luciferFlyModel, LuciferBasicView luciferView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferFlyModel, luciferView, dynamicObjectsInScene);
		this.luciferFlyModel = luciferFlyModel;
		this.luciferView = luciferView;
	}
	
	public LuciferBasicModel getLuciferFlyModel() {
		return luciferFlyModel;
	}

	public LuciferBasicView getLuciferFlyView() {
		return luciferView;
	}

	public void setLuciferFlyModel(LuciferFlyModel luciferFlyModel) {
		this.luciferFlyModel = luciferFlyModel;
	}

	public void setLuciferFlyView(LuciferBasicView luciferView) {
		this.luciferView = luciferView;
	}

	public void luciferMoveFly(boolean isLeftPressed, boolean isRightPressed) {
		if(isLeftPressed && !isRightPressed) {
			this.luciferFlyModel.setDx(-this.luciferFlyModel.getLuciferSpeed());
		} else if(!isLeftPressed && isRightPressed) {
			this.luciferFlyModel.setDx(this.luciferFlyModel.getLuciferSpeed());
		} else if(!isLeftPressed && !isRightPressed) {
			this.luciferFlyModel.setDx(0);
		}
		if(this.luciferFlyModel.getAnimationCounter() >= LuciferBasicModel.getAnimationTime()) {
			this.luciferView.luciferFly();
		}
	}
	
	public void luciferAttackFly(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed) {
		if(isMeleeAttackPressed) {
			this.luciferView.luciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferFlyModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferView.luciferFlyFireball();
			this.luciferFlyModel.setRangedAttackChargeCounter(0);
			this.luciferFlyModel.setAnimationCounter(0);
    		FireBallModel newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 90, 0, -LuciferBasicModel.getRangedAttackSpeed(), LuciferBasicModel.getRangedAttackDamage());
			FireBallView newFireBallView = new FireBallView(luciferView.getLayer(), newFireBallModel);
		    this.addNewObjectInScene(new FireBallController(newFireBallModel, newFireBallView));
		} else if(isFinalAttackPressed) {
			//To implement
		}
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		this.luciferView.getLuciferHealthView().getStatusBar().setWidth(this.luciferView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferFlyModel.getMaxHealth());
    } 

}
