package ala.models;

import java.util.List;

import ala.controllers.GameObjectController;


public interface canCreateObjectsInScene {//It is abstract because it can't be implemented by everyone
	
	//Methods:
	public static void addGameObject(List<GameObjectController> objectsInScene, GameObjectController newGameObjectController) {
		objectsInScene.add(newGameObjectController);
	};
}
