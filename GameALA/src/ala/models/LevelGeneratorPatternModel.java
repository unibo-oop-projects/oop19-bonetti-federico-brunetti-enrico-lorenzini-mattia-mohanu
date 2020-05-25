package ala.models;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.AnimationTimer;

public abstract class LevelGeneratorPatternModel {
	
	//Attributes:
	private AnimationTimer gameLoop;
	
	private List<StandardEnemyModel> standardEnemyModels;
	
	private List<GameObjectModel> staticObjectsInSceneModels;
	
	private LuciferBasicModel luciferBasicModel;
	
	private BackgroundPatternModel backgroundPatternModel;
	
	private DrawNormalLevelModel drawLevelModel;
	
	//Constructor:
	public LevelGeneratorPatternModel(int lvlNumber, int lvlType) {
		this.standardEnemyModels = new ArrayList<StandardEnemyModel>();
		this.staticObjectsInSceneModels = new ArrayList<GameObjectModel>();
		this.luciferBasicModel = new LuciferBasicModel();
		
		this.drawLevelModel = new DrawNormalLevelModel(lvlNumber , lvlType, this.getStaticObjectsInSceneModels(), this.getStandardEnemyModels(), this.luciferBasicModel);
		
		this.backgroundPatternModel = new BackgroundPatternModel();
	}

	//Getters&Setters:
	public AnimationTimer getGameLoop() {
		return gameLoop;
	}

	public List<StandardEnemyModel> getStandardEnemyModels() {
		return standardEnemyModels;
	}

	public void setStandardEnemyModels(List<StandardEnemyModel> standardEnemyModels) {
		this.standardEnemyModels = standardEnemyModels;
	}

	public List<GameObjectModel> getStaticObjectsInSceneModels() {
		return staticObjectsInSceneModels;
	}

	public void setStaticObjectsInSceneModels(List<GameObjectModel> staticObjectsInSceneModels) {
		this.staticObjectsInSceneModels = staticObjectsInSceneModels;
	}

	public void setGameLoop(AnimationTimer gameLoop) {
		this.gameLoop = gameLoop;
	}

	public BackgroundPatternModel getBackgroundPatternModel() {
		return backgroundPatternModel;
	}

	public void setBackgroundPatternModel(BackgroundPatternModel backgroundPatternModel) {
		this.backgroundPatternModel = backgroundPatternModel;
	}

	public DrawNormalLevelModel getDrawLevelModel() {
		return drawLevelModel;
	}

	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}
	
}
