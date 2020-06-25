package ala.controllers;

import ala.models.GameObjectModel;
import ala.views.GameObjectView;

/**
 * GameObjectController class
 * 
 */
public abstract class GameObjectController{

    //Attributes:
	private GameObjectModel gameObjectModel;
    private GameObjectView gameObjectView;

    //Constructors:
    /**
     * Contructor
     * 
     * @param gameObjectModel
     * @param gameObjectView
     * 
     */
    public GameObjectController(GameObjectModel gameObjectModel, GameObjectView gameObjectView) {
    	this.gameObjectModel = gameObjectModel;
    	this.gameObjectView = gameObjectView;
    }
 
    //Getters&setters:
	public GameObjectModel getGameObjectModel() {
		return gameObjectModel;
	}

	public void setGameObjectModel(GameObjectModel gameObjectModel) {
		this.gameObjectModel = gameObjectModel;
	}

	public GameObjectView getGameObjectView() {
		return gameObjectView;
	}

	public void setGameObjectView(GameObjectView gameObjectView) {
		this.gameObjectView = gameObjectView;
	}
	
}

