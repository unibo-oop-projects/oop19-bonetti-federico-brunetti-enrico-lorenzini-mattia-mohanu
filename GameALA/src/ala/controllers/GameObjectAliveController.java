package ala.controllers;

import java.util.List;
import ala.models.GameObjectAliveModel;
import ala.views.GameObjectAliveView;

/**
 * GameObjectAlive controller class
 * 
 */
public abstract class GameObjectAliveController extends DynamicGameObjectController{
	//Attributes:
	private GameObjectAliveModel gameObjectAliveModel;
	private GameObjectAliveView gameObjectAliveView;
	
	private static List<DynamicGameObjectController> dynamicObjectsInScene;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param gameObjectAliveModel
	 * @param gameObjectAliveView
	 * @param dynamicObjectsInScene
	 * 
	 */
	public GameObjectAliveController( GameObjectAliveModel gameObjectAliveModel, GameObjectAliveView gameObjectAliveView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(gameObjectAliveModel, gameObjectAliveView);
		
		GameObjectAliveController.dynamicObjectsInScene = dynamicObjectsInScene;
		this.gameObjectAliveModel = gameObjectAliveModel;
		this.gameObjectAliveView = gameObjectAliveView;
	}
	
	//Getters&Setters:
	public static List<DynamicGameObjectController> getDynamicObjectsInScene() {
		return dynamicObjectsInScene;
	}

	public static void setObjectsInScene(List<DynamicGameObjectController> dynamicObjectsInScene) {
		GameObjectAliveController.dynamicObjectsInScene = dynamicObjectsInScene;
	}
	
	public GameObjectAliveModel getGameObjectAliveModel() {
		return gameObjectAliveModel;
	}
	public void setGameObjectAliveModel(GameObjectAliveModel gameObjectAliveModel) {
		this.gameObjectAliveModel = gameObjectAliveModel;
	}
	public GameObjectAliveView getGameObjectAliveView() {
		return gameObjectAliveView;
	}
	public void setGameObjectAliveView(GameObjectAliveView gameObjectAliveView) {
		this.gameObjectAliveView = gameObjectAliveView;
	}
	
	//Methods:
	/**
	 * update lifepoints of a GameObjectAlive object
	 * 
	 * @param damage
	 * 		  need to know damage value to decrease health points
	 * 
	 */
	public void gettingDamaged(double damage) {
    	this.gameObjectAliveModel.setHealth(this.gameObjectAliveModel.getHealth() - damage);
	}
	
	/**
	 * add a GameObjectAlive object to dynamicObjectInScene list
	 * 
	 * @param newDynamicGameObjectController
	 * 		  need the DynamiObjectController to add to dynamicObjectsInScene list
	 */
	public void addNewObjectInScene(DynamicGameObjectController newDynamicGameObjectController) {
		GameObjectAliveController.dynamicObjectsInScene.add(newDynamicGameObjectController);
	}
}
