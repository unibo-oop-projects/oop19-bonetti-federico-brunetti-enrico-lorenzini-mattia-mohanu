package ala.controllers;

import java.util.List;

import ala.models.MicheleModel;
import ala.views.MicheleView;

public class MicheleController extends GameObjectAliveController{
	private MicheleModel micheleModel;
	private MicheleView micheleView;
	
	public MicheleController(MicheleModel micheleModel, MicheleView micheleView, List<DynamicGameObjectController> dynamicObjectsInScene){
		super(micheleModel, micheleView.getMicheleVisualEntity(), dynamicObjectsInScene);
		this.micheleModel = micheleModel;
		this.micheleView = micheleView;
	}
	
    public void checkPosition() {
    	this.checkMichelePosition();
    //	this.checkFireBall();
    //	this.checkFireRain();
    }

    private void checkMichelePosition() {
    	this.micheleModel.setX(400 + this.micheleView.getMichele().translateXProperty().getValue());
	    this.micheleModel.setY(-450 + this.micheleView.getMichele().translateYProperty().getValue());
        this.micheleModel.manualHitBoxMovement(400 + micheleView.getMichele().translateXProperty().getValue(), 400 + micheleView.getMichele().translateXProperty().getValue() + micheleModel.getWidth(), -450 + micheleView.getMichele().translateYProperty().getValue(), -450 + micheleView.getMichele().translateYProperty().getValue() + this.micheleModel.getHeight());
	}
 
/*    private void checkFireBall() {
    	this.cerberoModel.getFireBallModel().setX(-400 + this.cerberoView.getFireBallView().getLayer().translateXProperty().getValue());
	   	this.cerberoModel.getFireBallModel().setY(400 + this.cerberoView.getFireBallView().getLayer().translateYProperty().getValue());
	    this.cerberoModel.getFireBallModel().manualHitBoxMovement(this.getCerberoModel().getFireBallModel().getX(), this.getCerberoModel().getFireBallModel().getX() + 128, this.getCerberoModel().getFireBallModel().getY(), this.getCerberoModel().getFireBallModel().getY() + 78);
	}

	private void checkFireRain() {
     	this.cerberoModel.getFireRainModel().getFireBallModelA().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelA().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelB().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelB().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelC().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelC().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelA().getHitBox().manualHitBoxMovement(cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);
     	this.cerberoModel.getFireRainModel().getFireBallModelB().getHitBox().manualHitBoxMovement(300 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), 300 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);
     	this.cerberoModel.getFireRainModel().getFireBallModelC().getHitBox().manualHitBoxMovement(600 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), 600 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);		
	} */

	public MicheleModel getMicheleModel() {
		return micheleModel;
	}

	public MicheleView getMicheleView() {
		return micheleView;
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		micheleView.getMicheleHealthBar().getStatusBar().setWidth(micheleView.getMicheleHealthBar().getStatusBar().getWidth() - (damage*1000)/micheleModel.getMaxHealth());
	}
}
