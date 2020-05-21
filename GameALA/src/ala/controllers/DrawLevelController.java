package ala.controllers;

import java.util.List;

import ala.models.DrawLevelModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.views.DrawLevelView;
import ala.views.ParadiseShootingEnemyView;
import ala.views.StandardEnemyView;

public class DrawLevelController {
	
	private DrawLevelModel drawLevelModel;
	private DrawLevelView drawLevelView;
	
	private List<GameObjectController> staticObjectsInScene; 
    private List<GameObjectAliveController> aliveCharactersInSceneControllers; 
    private List<DynamicGameObjectController> dynamicObjectsInScene;
	
	public DrawLevelController (DrawLevelModel drawLevelModel, DrawLevelView drawLevelView, List<GameObjectController> staticObjectsInScene, List<GameObjectAliveController> aliveCharactersInSceneControllers,List<DynamicGameObjectController> dynamicObjectsInScene ) {
		this.drawLevelModel = drawLevelModel;
		this.drawLevelView = drawLevelView;
		this.staticObjectsInScene = staticObjectsInScene;
		this.aliveCharactersInSceneControllers = aliveCharactersInSceneControllers;
		this.dynamicObjectsInScene=dynamicObjectsInScene;
		
		this.initContentController();
	}
	
	private void initContentController() {
		//Enemies
	    for(int i=0; i<this.drawLevelView.getAliveCharactersInSceneViews().size();i++) {
	    		switch(this.drawLevelView.getAliveCharactersInSceneViews().get(i).getGameObjectModel().getType()) {
	    		case "Shooting Angel":
	    			this.aliveCharactersInSceneControllers.add(
	    					new ParadiseShootingEnemyController((ParadiseShootingEnemyModel)(this.drawLevelModel.getAliveCharactersInSceneModels().get(i)),
	    					(ParadiseShootingEnemyView)(this.drawLevelView.getAliveCharactersInSceneViews().get(i)),
	    					this.dynamicObjectsInScene));
	    			break;
	    		//ecc... for all enemies
	    			
	    		}
			}
	    
	}

	//Getter & Setter
	public DrawLevelModel getDrawLevelModel() {
		return drawLevelModel;
	}

	public DrawLevelView getDrawLevelView() {
		return drawLevelView;
	}

	public List<GameObjectAliveController> getAliveCharactersInScene() {
		return aliveCharactersInSceneControllers;
	}

	public List<GameObjectController> getStaticObjectsInScene() {
		return staticObjectsInScene;
	}

}
