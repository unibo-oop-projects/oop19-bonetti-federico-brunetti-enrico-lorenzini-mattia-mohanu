package ala.controllers;

import java.util.List;
import ala.models.*;
import ala.views.CerberoView;

/**
 * Cerbero's controller class
 * 
 */
public class CerberoController implements BossPositionController {
	
	//Attributes:
	private CerberoModel cerberoModel;
	private CerberoView cerberoView;

	private CerberoImportantHeadController importantHeadController;

	private FireBallController fireBallController;
	private FireRainController fireRainController;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param cerberoModel
	 *        A refer to all the model components which are part of Cerbero
	 * @param cerberoView
	 *        A refer to all the view components which are part of Cerbero
	 * @param dynamicObjectsInScene
	 *        A refer to the list that contains all the attacks, in this way Cerbero can add his attacks on this list
	 *        in order to let the main loop to menage the collisions.
	 *        This connects the Federico to the Mattia part.
	 */
	public CerberoController(CerberoModel cerberoModel, CerberoView cerberoView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		//Set the local refer to the CerberoModel
		this.cerberoModel = cerberoModel;
		//Set the local refer to the CerberoView
		this.cerberoView = cerberoView;
		
		//Create the controllers for the attacks of Cerbero connecting data from model and graphic from view:
		//Create the fireball attack controller
		this.fireBallController = new FireBallController(this.cerberoModel.getFireBallModel(), this.cerberoView.getFireBallView());
		//Create the firerain attack controller
		this.fireRainController = new FireRainController(this.cerberoModel.getFireRainModel(), this.cerberoView.getFireRainView());
		
		/*
		 * Create the controller for the important head which is the real important component of Cerbero that
		 * represent the entity on screen that take and get damage and menage the life
		 */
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
 
	@Override
	/**
	    * this method update the positions
	    * 
	    */
	public void checkPosition() {
    	this.checkCerberoPosition();
    	this.checkFireBall();
    	this.checkFireRain();
    }
	
	/**
	    * update Cerbero position and hitbox movement
	    * 
	    */
    private void checkCerberoPosition() {
    	this.cerberoModel.getFirstHead().setX(1200 + this.cerberoView.getCerberoLayer().translateXProperty().getValue());
	    this.cerberoModel.getFirstHead().setY(300 + this.cerberoView.getCerberoLayer().translateYProperty().getValue());
        this.cerberoModel.getFirstHead().manualHitBoxMovement(1200 + cerberoView.getCerberoLayer().translateXProperty().getValue() + 100, 1200 + cerberoView.getCerberoLayer().translateXProperty().getValue() + this.cerberoModel.getFirstHead().getWidth(), 100 + 300 + cerberoView.getCerberoLayer().translateYProperty().getValue(), 300 + cerberoView.getCerberoLayer().translateYProperty().getValue() + this.cerberoModel.getFirstHead().getHeight());
	}
 
    /**
	    * update Fireball position and hitbox movement
	    * 
	    */
    private void checkFireBall() {
    	this.cerberoModel.getFireBallModel().setX(-400 + this.cerberoView.getFireBallView().getLayer().translateXProperty().getValue());
	   	this.cerberoModel.getFireBallModel().setY(400 + this.cerberoView.getFireBallView().getLayer().translateYProperty().getValue());
	    this.cerberoModel.getFireBallModel().manualHitBoxMovement(this.getCerberoModel().getFireBallModel().getX(), this.getCerberoModel().getFireBallModel().getX() + 128, this.getCerberoModel().getFireBallModel().getY(), this.getCerberoModel().getFireBallModel().getY() + 78);
	}

    /**
	    * update FireRain position and hitbox movement
	    * 
	    */
	private void checkFireRain() {
     	this.cerberoModel.getFireRainModel().getFireBallModelA().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelA().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelB().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 200);
     	this.cerberoModel.getFireRainModel().getFireBallModelB().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelC().setX(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 400);
     	this.cerberoModel.getFireRainModel().getFireBallModelC().setY(this.cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue());
     	this.cerberoModel.getFireRainModel().getFireBallModelA().getHitBox().manualHitBoxMovement(cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);
     	this.cerberoModel.getFireRainModel().getFireBallModelB().getHitBox().manualHitBoxMovement(300 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), 300 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);
     	this.cerberoModel.getFireRainModel().getFireBallModelC().getHitBox().manualHitBoxMovement(600 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue(), 600 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateXProperty().getValue() + 128, -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue(), -400 + cerberoView.getFireRainView().getFireBallViewA().getLayer().translateYProperty().getValue() + 78);		
	}
	
	/**
	  * check and update Cerbero's lifepoints
	  * 
	  * @param damage
	  * 	   need to know damage value to set how much decrease Cerbero's health bar
	  */
	public void gettingDamaged(double damage) {
		this.importantHeadController.gettingDamaged(damage);
		cerberoView.getCerberoHealthBar().getStatusBar().setWidth(cerberoView.getCerberoHealthBar().getStatusBar().getWidth() - (damage*1000)/cerberoModel.getFirstHead().getMaxHealth());
		if(!this.getImportantHeadController().getImportantHeadModel().isAlive()) {
			this.cerberoView.explode();
		}
	}
	
	
}
