package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.LuciferBasicModel;
import ala.views.FireBallView;
import ala.views.LuciferBasicView;

public class LuciferFlyController extends LuciferBasicController {
	
	private LuciferBasicModel luciferBasicModel;
	private LuciferBasicView luciferView;
	
	public LuciferFlyController(LuciferBasicModel luciferBasicModel, LuciferBasicView luciferView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferBasicModel, luciferView, dynamicObjectsInScene);
		this.luciferBasicModel = luciferBasicModel;
		this.luciferView = luciferView;
	}
	
	public LuciferBasicModel getLuciferFlyModel() {
		return luciferBasicModel;
	}

	public LuciferBasicView getLuciferFlyView() {
		return luciferView;
	}

	public void setLuciferFlyModel(LuciferBasicModel luciferBasicModel) {
		this.luciferBasicModel = luciferBasicModel;
	}

	public void setLuciferFlyView(LuciferBasicView luciferView) {
		this.luciferView = luciferView;
	}

	public void luciferMoveFly(boolean isLeftPressed, boolean isRightPressed) {
		if(isLeftPressed && !isRightPressed) {
			this.luciferBasicModel.setDx(-LuciferBasicModel.getLuciferSpeed());
		} else if(!isLeftPressed && isRightPressed) {
			this.luciferBasicModel.setDx(LuciferBasicModel.getLuciferSpeed());
		} else if(!isLeftPressed && !isRightPressed) {
			this.luciferBasicModel.setDx(0);
		}
		if(this.luciferBasicModel.getAnimationCounter() >= LuciferBasicModel.getAnimationTime()) {
			this.luciferView.luciferFly();
		}
	}
	
	public void luciferAttackFly(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed) {
		if(isMeleeAttackPressed) {
			this.luciferView.luciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferBasicModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferView.luciferFlyFireball();
			this.luciferBasicModel.setRangedAttackChargeCounter(0);
			this.luciferBasicModel.setAnimationCounter(0);
    		FireBallModel newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 90, 0, -LuciferBasicModel.getRangedAttackSpeed(), LuciferBasicModel.getRangedAttackDamage());
			FireBallView newFireBallView = new FireBallView(luciferView.getLayer(), newFireBallModel);
		    this.addNewObjectInScene(new FireBallController(newFireBallModel, newFireBallView));
		} else if(isFinalAttackPressed) {
			//To implement
		}
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		this.luciferView.getLuciferHealthView().getStatusBar().setWidth(this.luciferView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferBasicModel.getMaxHealth());
    } 

}
