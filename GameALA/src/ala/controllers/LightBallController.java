package ala.controllers;

import ala.models.LightBallModel;
import ala.views.LightBallView;

/**
 * LightBallController class
 * 
 */
public class LightBallController extends DynamicGameObjectController {

	//Attributes:
	private LightBallModel lightBallModel;
	private LightBallView lightBallView;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param lightBallModel
	 * @param lightBallView
	 * 
	 */
	public LightBallController(LightBallModel lightBallModel, LightBallView lightBallView){
		super(lightBallModel, lightBallView);
		this.lightBallModel = lightBallModel;
		this.lightBallView = lightBallView;
	}
	
	//Getters & Setter:
	public LightBallModel getLightBallModel() {
		return lightBallModel;
	}

	public void setLightBallModel(LightBallModel lightBallModel) {
		this.lightBallModel = lightBallModel;
	}

	public LightBallView getLightBallView() {
		return lightBallView;
	}

	public void setLightBallView(LightBallView lightBallView) {
		this.lightBallView = lightBallView;
	}
}
