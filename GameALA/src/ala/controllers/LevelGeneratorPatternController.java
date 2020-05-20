package ala.controllers;

import java.util.ArrayList;
import java.util.List;

public class LevelGeneratorPatternController {
	
    //Sprites(GameObjects) container except for Boss related objects:
    private List<GameObjectController> staticObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<DynamicGameObjectController> dynamicObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<GameObjectAliveController> aliveCharactersInScene; 
    
    //Constructor:
    public LevelGeneratorPatternController() {
    	this.staticObjectsInScene = new ArrayList<GameObjectController>();
        this.aliveCharactersInScene = new ArrayList<GameObjectAliveController>();
        this.dynamicObjectsInScene = new ArrayList<DynamicGameObjectController>();
    }

    //getters&Setters:
	public List<GameObjectController> getStaticObjectsInScene() {
		return staticObjectsInScene;
	}

	public void setStaticObjectsInScene(List<GameObjectController> staticObjectsInScene) {
		this.staticObjectsInScene = staticObjectsInScene;
	}

	public List<DynamicGameObjectController> getDynamicObjectsInScene() {
		return dynamicObjectsInScene;
	}

	public void setDynamicObjectsInScene(List<DynamicGameObjectController> dynamicObjectsInScene) {
		this.dynamicObjectsInScene = dynamicObjectsInScene;
	}

	public List<GameObjectAliveController> getAliveCharactersInScene() {
		return aliveCharactersInScene;
	}

	public void setAliveCharactersInScene(List<GameObjectAliveController> aliveCharactersInScene) {
		this.aliveCharactersInScene = aliveCharactersInScene;
	}
    
    
    
}
