package ala.controllers;

import java.util.List;
import ala.models.*;
import ala.views.CerberoView;

public class CerberoController {
	//Attributes:
	private CerberoModel cerberoModel;
	private CerberoView cerberoView;

	private CerberoImportantHeadController importantHeadController;

	private FireBallController fireBallController;
	private FireRainController fireRainController;
	
	//Constructor:
	public CerberoController(CerberoModel cerberoModel, CerberoView cerberoView, FireBallController fireBallController, FireRainController fireRainController, List<DynamicGameObjectController> dynamicObjectsInScene) {
		this.cerberoModel = cerberoModel;
		this.cerberoView = cerberoView;
		this.fireBallController = fireBallController;
		this.fireRainController = fireRainController;
		this.importantHeadController = new CerberoImportantHeadController(cerberoModel.getFirstHead(), cerberoView.getFirstHead(), dynamicObjectsInScene);
	}

	//Getters&Setters:
	public CerberoModel getCerberoModel() {
		return cerberoModel;
	}

	public CerberoView getCerberoView() {
		return cerberoView;
	}

	public void setCerberoModel(CerberoModel cerberoModel) {
		this.cerberoModel = cerberoModel;
	}

	public void setCerberoView(CerberoView cerberoView) {
		this.cerberoView = cerberoView;
	}

	public CerberoImportantHeadController getImportantHeadController() {
		return importantHeadController;
	}

	public FireBallController getFireBallController() {
		return fireBallController;
	}

	public void setFireBallController(FireBallController fireBallController) {
		this.fireBallController = fireBallController;
	}

	public FireRainController getFireRainController() {
		return fireRainController;
	}

	public void setFireRainController(FireRainController fireRainController) {
		this.fireRainController = fireRainController;
	}

	public void setImportantHeadController(CerberoImportantHeadController importantHeadController) {
		this.importantHeadController = importantHeadController;
	}

	//Methods:
    public void checkPosition() {
    	this.checkCerberoPosition();
    	this.checkFireBall();
    	this.checkFireRain();
    }

    public void checkCerberoPosition() {
    	this.cerberoModel.getFirstHead().setX(1200 + this.cerberoView.getCerberoLayer().translateXProperty().getValue());
	    this.cerberoModel.getFirstHead().setY(300 + this.cerberoView.getCerberoLayer().translateYProperty().getValue());
        this.cerberoModel.getFirstHead().manualHitBoxMovement(1200 + cerberoView.getCerberoLayer().translateXProperty().getValue() + 100, 1200 + cerberoView.getCerberoLayer().translateXProperty().getValue() + this.cerberoModel.getFirstHead().getWidth(), 100 + 300 + cerberoView.getCerberoLayer().translateYProperty().getValue(), 300 + cerberoView.getCerberoLayer().translateYProperty().getValue() + this.cerberoModel.getFirstHead().getHeight());
	}
 
    public void checkFireBall() {
    	this.cerberoModel.getFireBallModel().setX(-400 + this.cerberoView.getFireBallView().getLayer().translateXProperty().getValue());
	   	this.cerberoModel.getFireBallModel().setY(400 + this.cerberoView.getFireBallView().getLayer().translateYProperty().getValue());
	    this.cerberoModel.getFireBallModel().manualHitBoxMovement(this.getCerberoModel().getFireBallModel().getX(), this.getCerberoModel().getFireBallModel().getX() + 128, this.getCerberoModel().getFireBallModel().getY(), this.getCerberoModel().getFireBallModel().getY() + 78);
	}

	public void checkFireRain() {
     	this.cerberoModel.getFireRainModel().getFireBallModelA().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelA().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelB().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelB().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelC().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelC().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelA().getHitBox().manualHitBoxMovement(cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);
     	this.cerberoModel.getFireRainModel().getFireBallModelB().getHitBox().manualHitBoxMovement(cerberoView.getFireRainView().getFireBallViewB().getLayer().translateXProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);
     	this.cerberoModel.getFireRainModel().getFireBallModelC().getHitBox().manualHitBoxMovement(cerberoView.getFireRainView().getFireBallViewC().getLayer().translateXProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);		
	}
	
	public void gettingDamaged(double damage) {
		this.importantHeadController.gettingDamaged(damage);
		cerberoView.getCerberoHealthBar().getStatusBar().setWidth(cerberoView.getCerberoHealthBar().getStatusBar().getWidth() - (damage*1000)/cerberoModel.getFirstHead().getMaxHealth());
		if(!this.getImportantHeadController().getImportantHeadModel().isAlive()) {
			this.cerberoView.explode();
		}
	}
	
	
}
