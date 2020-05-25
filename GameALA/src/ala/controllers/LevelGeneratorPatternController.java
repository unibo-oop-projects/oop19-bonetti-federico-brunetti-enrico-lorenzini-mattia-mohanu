package ala.controllers;

import java.util.ArrayList;
import java.util.List;

import ala.models.LevelGeneratorPatternModel;
import ala.views.LevelGeneratorPatternView;

public class LevelGeneratorPatternController {
	
	//Attributes:
	private LevelGeneratorPatternModel levelGeneratorPatternModel;//It isn't accessible from out of the class because if the controller wants to access it schould go to dirce access the model without pass from the view.
  	private LevelGeneratorPatternView levelGeneratorPatternview;
  	
    //Sprites(GameObjects) container except for Boss related objects:
    private List<GameObjectController> staticObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<DynamicGameObjectController> dynamicObjectsInScene; //to pass at every controller for permit their to generate gameobjects.
    private List<GameObjectAliveController> aliveCharactersInScene; 
    
    //Lucifer:
    private LuciferBasicController luciferBasicController;
    
	private DrawNormalLevelController drawLevelController;
  	
    //Constructor:
    public LevelGeneratorPatternController(LevelGeneratorPatternModel levelGeneratorPatternModel, LevelGeneratorPatternView levelGeneratorPatternView) {
    	this.staticObjectsInScene = new ArrayList<GameObjectController>();
        this.aliveCharactersInScene = new ArrayList<GameObjectAliveController>();
        this.dynamicObjectsInScene = new ArrayList<DynamicGameObjectController>();
        this.luciferBasicController = new LuciferBasicController();
        
        this.levelGeneratorPatternModel = levelGeneratorPatternModel;
        this.levelGeneratorPatternview = levelGeneratorPatternView;
        
        this.drawLevelController = new DrawNormalLevelController(this.levelGeneratorPatternModel.getDrawLevelModel(), this.levelGeneratorPatternview.getDrawLevelView(), this.getStaticObjectsInScene(), this.getAliveCharactersInScene(), this.getDynamicObjectsInScene(), this.luciferBasicController);
    	//Fare costruttori di dafault per tutti.
    }

    //getters&Setters:
	public List<GameObjectController> getStaticObjectsInScene() {
		return staticObjectsInScene;
	}

	public List<DynamicGameObjectController> getDynamicObjectsInScene() {
		return dynamicObjectsInScene;
	}

	public List<GameObjectAliveController> getAliveCharactersInScene() {
		return aliveCharactersInScene;
	}

	public LevelGeneratorPatternModel getLevelGeneratorPatternModel() {
		return levelGeneratorPatternModel;
	}

	public LevelGeneratorPatternView getLevelGeneratorPatternview() {
		return levelGeneratorPatternview;
	}

	public DrawNormalLevelController getDrawLevelController() {
		return drawLevelController;
	}

	public LuciferBasicController getLuciferBasicController() {
		return luciferBasicController;
	}
}
