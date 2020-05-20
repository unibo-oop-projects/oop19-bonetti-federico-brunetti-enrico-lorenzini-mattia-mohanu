package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.models.LuciferBasicModel;
import ala.models.LuciferFlyModel;
import ala.views.FireBallView;
import ala.views.LuciferBasicView;

public class LuciferFlyController extends LuciferBasicController {
	
<<<<<<< HEAD
	private LuciferBasicModel luciferBasicModel;
	private LuciferBasicView luciferBasicView;
	
	public LuciferFlyController(LuciferBasicModel luciferBasicModel, LuciferBasicView luciferBasicView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferBasicModel, luciferBasicView, dynamicObjectsInScene);
		this.luciferBasicModel = luciferBasicModel;
		this.luciferBasicView = luciferBasicView;
=======
	private LuciferFlyModel luciferFlyModel;
	private LuciferBasicView luciferView;
	
	public LuciferFlyController(LuciferFlyModel luciferFlyModel, LuciferBasicView luciferView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferFlyModel, luciferView, dynamicObjectsInScene);
		this.luciferFlyModel = luciferFlyModel;
		this.luciferView = luciferView;
>>>>>>> bf008a121f94cbeafdcfc6eabcd0057a20b9ec35
	}
	
	public LuciferBasicModel getLuciferFlyModel() {
		return luciferFlyModel;
	}

	public LuciferBasicView getLuciferFlyView() {
		return luciferBasicView;
	}

	public void setLuciferFlyModel(LuciferFlyModel luciferFlyModel) {
		this.luciferFlyModel = luciferFlyModel;
	}

	public void setLuciferFlyView(LuciferBasicView luciferView) {
		this.luciferBasicView = luciferView;
	}

	public void luciferMoveFly(boolean isLeftPressed, boolean isRightPressed) {
		if(isLeftPressed && !isRightPressed) {
			this.luciferFlyModel.setDx(-this.luciferFlyModel.getLuciferSpeed());
		} else if(!isLeftPressed && isRightPressed) {
			this.luciferFlyModel.setDx(this.luciferFlyModel.getLuciferSpeed());
		} else if(!isLeftPressed && !isRightPressed) {
			this.luciferFlyModel.setDx(0);
		}
<<<<<<< HEAD
		if(this.luciferBasicModel.getAnimationCounter() >= LuciferBasicModel.getAnimationTime()) {
			this.luciferBasicView.luciferFly();
=======
		if(this.luciferFlyModel.getAnimationCounter() >= LuciferBasicModel.getAnimationTime()) {
			this.luciferView.luciferFly();
>>>>>>> bf008a121f94cbeafdcfc6eabcd0057a20b9ec35
		}
	}
	
	public void luciferAttackFly(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed) {
		if(isMeleeAttackPressed) {
<<<<<<< HEAD
			this.luciferBasicView.luciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferBasicModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferBasicView.luciferFlyFireball();
			this.luciferBasicModel.setRangedAttackChargeCounter(0);
			this.luciferBasicModel.setAnimationCounter(0);
    		FireBallModel newFireBallModel = new FireBallModel(luciferBasicView.getImageView().getLayoutX() + luciferBasicView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferBasicView.getImageView().getLayoutY(), 90, 0, -LuciferBasicModel.getRangedAttackSpeed(), LuciferBasicModel.getRangedAttackDamage());
			FireBallView newFireBallView = new FireBallView(luciferBasicView.getLayer(), newFireBallModel);
=======
			this.luciferView.luciferFlyScratch();
		} else if(isRangedAttackPressed && this.luciferFlyModel.getRangedAttackChargeCounter() >= LuciferBasicModel.getRangedAttackChargeTime()) {
			this.luciferView.luciferFlyFireball();
			this.luciferFlyModel.setRangedAttackChargeCounter(0);
			this.luciferFlyModel.setAnimationCounter(0);
    		FireBallModel newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 90, 0, -LuciferBasicModel.getRangedAttackSpeed(), LuciferBasicModel.getRangedAttackDamage());
			FireBallView newFireBallView = new FireBallView(luciferView.getLayer(), newFireBallModel);
>>>>>>> bf008a121f94cbeafdcfc6eabcd0057a20b9ec35
		    this.addNewObjectInScene(new FireBallController(newFireBallModel, newFireBallView));
		} else if(isFinalAttackPressed) {
			//To implement
		}
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
<<<<<<< HEAD
		this.luciferBasicView.getLuciferHealthView().getStatusBar().setWidth(this.luciferBasicView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferBasicModel.getMaxHealth());
=======
		this.luciferView.getLuciferHealthView().getStatusBar().setWidth(this.luciferView.getLuciferHealthView().getStatusBar().getWidth() - (damage*100)/this.luciferFlyModel.getMaxHealth());
>>>>>>> bf008a121f94cbeafdcfc6eabcd0057a20b9ec35
    } 

}
