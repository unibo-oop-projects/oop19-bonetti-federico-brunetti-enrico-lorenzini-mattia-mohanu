package ala.controllers;

import java.util.List;

import ala.models.CainoModel;
import ala.views.CainoView;

public class CainoController extends GameObjectAliveController{
	private CainoModel cainoModel;
	private CainoView cainoView;
	private MoonController moonController;
	private FireBallController fireBallController;
	
	public CainoController(CainoModel cainoModel, CainoView cainoView, FireBallController fireBallController, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(cainoModel, cainoView.getCainoVisualEntity(), dynamicObjectsInScene);
		this.cainoModel = cainoModel;
		this.cainoView = cainoView;
		
		this.moonController = new MoonController(cainoModel.getMoonModel(), cainoView.getMoonView());
		this.fireBallController = fireBallController;
	}

	public MoonController getMoonController() {
		return moonController;
	}

	public CainoView getCainoView() {
		return cainoView;
	}

	public CainoModel getCainoModel() {
		return cainoModel;
	}
	
	public FireBallController getFireBallController() {
		return fireBallController;
	}

	public void setFireBallController(FireBallController fireBallController) {
		this.fireBallController = fireBallController;
	}

	public void checkPosition() {
    	this.checkCainoPosition();
    	this.checkFireBall();
    }

	private void checkCainoPosition() {
	   	this.cainoModel.setX(640 + this.cainoView.getCainoLayer().translateXProperty().getValue());
	    this.cainoModel.setY(-200 + this.cainoView.getCainoLayer().translateYProperty().getValue());
	    this.cainoModel.manualHitBoxMovement(640 + 70 + cainoView.getCainoLayer().translateXProperty().getValue(), 640 - 100 + cainoView.getCainoLayer().translateXProperty().getValue() + this.cainoModel.getWidth(), -200 + cainoView.getCainoLayer().translateYProperty().getValue(), -200 + cainoView.getCainoLayer().translateYProperty().getValue() + this.cainoModel.getHeight());	
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		cainoView.getCainoHealthView().getStatusBar().setWidth(cainoView.getCainoHealthView().getStatusBar().getWidth() - (damage*1000)/cainoModel.getMaxHealth());
		if(!this.cainoModel.isAlive()) {
			this.cainoView.getCainoVisualEntity().explode();
			this.cainoView.stop();
		}
	}


	private void checkFireBall() {
	    	this.cainoModel.getFireBallModel().setX(this.cainoView.getFireBallView().getLayer().translateXProperty().getValue());
		   	this.cainoModel.getFireBallModel().setY(-200 + this.cainoView.getFireBallView().getLayer().translateYProperty().getValue());
		    this.cainoModel.getFireBallModel().manualHitBoxMovement(this.getCainoModel().getFireBallModel().getX() + 100, this.getCainoModel().getFireBallModel().getX() + 78, this.getCainoModel().getFireBallModel().getY(), this.getCainoModel().getFireBallModel().getY() + 128);
		    System.out.println("FireBall X: " + this.cainoModel.getFireBallModel().getX());
		    System.out.println("FireBall Y: " + this.cainoModel.getFireBallModel().getY());
	}
}
