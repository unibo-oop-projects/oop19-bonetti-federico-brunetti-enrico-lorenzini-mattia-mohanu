package ala.controllers;

import ala.models.AsteroidModel;
import ala.views.AsteroidView;

public class AsteroidController extends DynamicGameObjectController {

	//Attributes:
	private AsteroidModel asteroidModel;
	private AsteroidView asteroidView;
	
	//Constructor:
	public AsteroidController(AsteroidModel asteroidModel, AsteroidView asteroidView){
		super(asteroidModel, asteroidView);
		this.asteroidModel = asteroidModel;
		this.asteroidView = asteroidView;
	}
	
	//Getters & Setter:
	public AsteroidModel getAsteroidModel() {
		return asteroidModel;
	}

	public void setAsteroidModel(AsteroidModel asteroidModel) {
		this.asteroidModel = asteroidModel;
	}

	public AsteroidView getAsteroidView() {
		return asteroidView;
	}

	public void setAsteroidView(AsteroidView asteroidView) {
		this.asteroidView = asteroidView;
	}
}
