package ala.controllers;

import java.util.List;

import ala.models.CainoModel;
import ala.views.CainoView;

public class CainoController extends GameObjectAliveController implements BossPositionController{
	private CainoModel cainoModel;
	private CainoView cainoView;
	private MoonController moonController;
	private AsteroidController asteroidController;
	
	public CainoController(CainoModel cainoModel, CainoView cainoView, AsteroidController asteroidController, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(cainoModel, cainoView.getCainoVisualEntity(), dynamicObjectsInScene);
		this.cainoModel = cainoModel;
		this.cainoView = cainoView;
		
		this.moonController = new MoonController(cainoModel.getMoonModel(), cainoView.getMoonView());
		this.asteroidController = asteroidController;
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
	
	public AsteroidController getAsteroidController() {
		return asteroidController;
	}

	public void setFireBallController(AsteroidController asteroidController) {
		this.asteroidController = asteroidController;
	}

	@Override
	public void checkPosition() {
    	this.checkCainoPosition();
    	this.checkFireBall();
    }

	private void checkCainoPosition() {
	   	this.cainoModel.setX(640 + this.cainoView.getCainoLayer().translateXProperty().getValue());
	    this.cainoModel.setY(-200 + this.cainoView.getCainoLayer().translateYProperty().getValue());
	    this.cainoModel.manualHitBoxMovement(640 + cainoView.getCainoLayer().translateXProperty().getValue(), 640 + cainoView.getCainoLayer().translateXProperty().getValue() + this.cainoModel.getWidth(), -200 + cainoView.getCainoLayer().translateYProperty().getValue(), -200 + cainoView.getCainoLayer().translateYProperty().getValue() + this.cainoModel.getHeight());	
	}
	
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		cainoView.getCainoHealthView().getStatusBar().setWidth(cainoView.getCainoHealthView().getStatusBar().getWidth() - (damage*1000)/cainoModel.getMaxHealth());
		if(!this.cainoModel.isAlive()) {
			this.cainoView.explode();
		}
	}

	private void checkFireBall() {
	    	this.cainoModel.getAsteroidModel().setX(this.cainoView.getAsteroidView().getLayer().translateXProperty().getValue());
		   	this.cainoModel.getAsteroidModel().setY(-200 + this.cainoView.getAsteroidView().getLayer().translateYProperty().getValue());
		    this.cainoModel.getAsteroidModel().manualHitBoxMovement(this.getCainoModel().getAsteroidModel().getX() + 70, this.getCainoModel().getAsteroidModel().getX() + 78, this.getCainoModel().getAsteroidModel().getY(), this.getCainoModel().getAsteroidModel().getY() + 128);
	}
}
