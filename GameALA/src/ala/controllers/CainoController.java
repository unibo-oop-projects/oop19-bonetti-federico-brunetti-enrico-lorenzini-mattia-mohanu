package ala.controllers;

import java.util.List;

import ala.models.CainoModel;
import ala.views.CainoView;

/**
 * the caino's controller class.
 *
 */

public class CainoController extends GameObjectAliveController implements BossPositionController{
	private CainoModel cainoModel;
	private CainoView cainoView;
	private MoonController moonController;
	private AsteroidController asteroidController;
	
	/**
     * Constructor
     * 
     * @param cainoModel
     * @param cainoView
     * @param asteroidController
     * @param dynamicObjectsInScene
     * 
     */
	public CainoController(CainoModel cainoModel, CainoView cainoView, AsteroidController asteroidController, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(cainoModel, cainoView.getCainoVisualEntity(), dynamicObjectsInScene);
		this.cainoModel = cainoModel;
		this.cainoView = cainoView;
		
		this.moonController = new MoonController(cainoModel.getMoonModel(), cainoView.getMoonView());
		this.asteroidController = asteroidController;
	}
	
	
    //Getters 'n setters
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
	
	//Methods:
	/**
	 * 	@Override
	 *  check the position of all the Caino's elements every sixtieth of seconds
	 */
	public void checkPosition() {
    	this.checkCainoPosition();
    	this.checkAsteroid();
    }

	/**
	 * 	
	 *  check the position of Caino every sixtieth of seconds
	 */
	private void checkCainoPosition() {
	   	this.cainoModel.setX(640 + this.cainoView.getCainoLayer().translateXProperty().getValue()); //640 because the initial postion of caino is x = 640
	    this.cainoModel.setY(-200 + this.cainoView.getCainoLayer().translateYProperty().getValue()); //-200 because the initial postion of caino is y = -200
	    this.cainoModel.manualHitBoxMovement(640 + cainoView.getCainoLayer().translateXProperty().getValue(), 640 + cainoView.getCainoLayer().translateXProperty().getValue() + this.cainoModel.getWidth(), -200 + cainoView.getCainoLayer().translateYProperty().getValue(), -200 + cainoView.getCainoLayer().translateYProperty().getValue() + this.cainoModel.getHeight());	
	}
	
	/**
	 * 	
	 *  check the position of the asteroids every sixtieth of seconds
	 */
	private void checkAsteroid() {
    	this.cainoModel.getAsteroidModel().setX(this.cainoView.getAsteroidView().getLayer().translateXProperty().getValue());
	   	this.cainoModel.getAsteroidModel().setY(-200 + this.cainoView.getAsteroidView().getLayer().translateYProperty().getValue()); //-200 because the initial postion of the astroid is y = -200
	    this.cainoModel.getAsteroidModel().manualHitBoxMovement(this.getCainoModel().getAsteroidModel().getX(), this.getCainoModel().getAsteroidModel().getX() + 64, this.getCainoModel().getAsteroidModel().getY(), this.getCainoModel().getAsteroidModel().getY() + 64);
    }
	
	/**
	 * 
	 * Subtract the damage to the health of the boss. IT managed the respective lenght of the Health bar and the death of Michele.
	 * 
	 * @param damage
	 * 		  need to know damage value to set how much decrease Cerbero's health bar
	 */
	public void gettingDamaged(double damage) {
		super.gettingDamaged(damage);
		cainoView.getCainoHealthView().getStatusBar().setWidth(cainoView.getCainoHealthView().getStatusBar().getWidth() - (damage*1000)/cainoModel.getMaxHealth());
		if(!this.cainoModel.isAlive()) {
			this.cainoView.explode();
		}
	}
}
