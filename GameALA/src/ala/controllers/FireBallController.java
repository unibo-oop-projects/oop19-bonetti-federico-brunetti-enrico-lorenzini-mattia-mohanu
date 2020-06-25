package ala.controllers;

import ala.models.FireBallModel;
import ala.views.FireBallView;

/**
 * FireBall controller class
 * 
 */
public class FireBallController extends DynamicGameObjectController{
	
	//Attributes:
	private FireBallModel fireBallModel;
	private FireBallView fireBallView;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param fireBallModel
	 * @param fireBallView
	 * 
	 */
	public FireBallController(FireBallModel fireBallModel, FireBallView fireBallView) {
		super(fireBallModel, fireBallView);
		this.fireBallModel = fireBallModel;
		this.fireBallView = fireBallView;
	}
	
	//Getter 'n Setter:
	public FireBallModel getFireBallModel() {
		return fireBallModel;
	}

	public void setFireBallModel(FireBallModel fireBallModel) {
		this.fireBallModel = fireBallModel;
	}

	public FireBallView getFireBallView() {
		return fireBallView;
	}

	public void setFireBallView(FireBallView fireBallView) {
		this.fireBallView = fireBallView;
	}

	
	
	
}
