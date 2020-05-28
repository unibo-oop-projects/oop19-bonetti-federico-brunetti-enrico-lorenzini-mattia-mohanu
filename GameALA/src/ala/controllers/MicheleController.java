package ala.controllers;

import java.util.List;

import ala.models.MicheleModel;
import ala.views.MicheleView;

public class MicheleController extends GameObjectAliveController implements BossPositionController{
	private MicheleModel micheleModel;
	private MicheleView micheleView;
	
	private FireBallController fireBallController;
	
	public MicheleController(MicheleModel micheleModel, MicheleView micheleView, List<DynamicGameObjectController> dynamicObjectsInScene){
		super(micheleModel, micheleView.getMicheleVisualEntity(), dynamicObjectsInScene);
		this.micheleModel = micheleModel;
		this.micheleView = micheleView;
		
		this.fireBallController = new FireBallController(this.micheleModel.getFireBallModel(), this.micheleView.getFireBallView());
	}
	
	@Override
    public void checkPosition() {
    	this.checkMichelePosition();
    	this.checkFireBall();
    }

    private void checkMichelePosition() {
    	this.micheleModel.setX(400 + this.micheleView.getMichele().translateXProperty().getValue());
        this.micheleModel.setY(-450 + this.micheleView.getMichele().translateYProperty().getValue());
        this.micheleModel.manualHitBoxMovement(400 + micheleView.getMichele().translateXProperty().getValue(), 400 + micheleView.getMichele().translateXProperty().getValue() + micheleModel.getWidth(), -450 + micheleView.getMichele().translateYProperty().getValue(), -450 + micheleView.getMichele().translateYProperty().getValue() + this.micheleModel.getHeight());
	}

    private void checkFireBall() {
    	this.micheleModel.getFireBallModel().setX(this.micheleView.getFireBallView().getLayer().translateXProperty().getValue());
       	this.micheleModel.getFireBallModel().setY(-200 + this.micheleView.getFireBallView().getLayer().translateYProperty().getValue());
        this.micheleModel.getFireBallModel().manualHitBoxMovement(this.getMicheleModel().getFireBallModel().getX(), this.getMicheleModel().getFireBallModel().getX() + 78, -200 + this.getMicheleModel().getFireBallModel().getY(), -200 + this.getMicheleModel().getFireBallModel().getY() + 128);
    }

	public MicheleModel getMicheleModel() {
		return micheleModel;
	}

	public MicheleView getMicheleView() {
		return micheleView;
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		micheleView.getMicheleHealthBar().getStatusBar().setWidth(micheleView.getMicheleHealthBar().getStatusBar().getWidth() - (damage*1000)/micheleModel.getMaxHealth());
		if(!this.micheleModel.isAlive()) {
			this.micheleView.getMicheleVisualEntity().explode();
			this.micheleView.stop();
		}
	}

	public FireBallController getFireBallController() {
		return fireBallController;
	}
}
