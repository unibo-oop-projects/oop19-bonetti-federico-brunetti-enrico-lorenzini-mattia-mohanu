package ala.models;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.AnimationTimer;

/**
 * LevelGeneratorPatternModel class
 * 
 */
public abstract class LevelGeneratorPatternModel {
	
	//Attributes:
	private static final int CHUNK_WIDTH = 60;
	private static final int CHUNCK_HEIGHT = 40;
	
	private int lvlNumber;
	private int lvlType;
	
	private int lvlHeight;
		
	private AnimationTimer gameLoop;
	
	private List<StandardEnemyModel> standardEnemyModels;
	
	private List<GameObjectModel> staticObjectsInSceneModels;
	
	private BackgroundPatternModel backgroundPatternModel;
	
	private LuciferBasicModel luciferBasicModel;
	
	//Constructor:
	/**
	  * Constructor
	  * 
	  * @param lvlNumber
	  * @param lvlType
	  * 
	  */
	public LevelGeneratorPatternModel(int lvlNumber, int lvlType) {
		
		this.standardEnemyModels = new ArrayList<StandardEnemyModel>();
		this.staticObjectsInSceneModels = new ArrayList<GameObjectModel>();
		
		this.lvlType = lvlType;
		this.lvlNumber = lvlNumber;
		
		this.backgroundPatternModel = new BackgroundPatternModel();
		
		this.initContentModel();
	}
	
	/**
	  * initialize map basing on level number
	  * 
	  */
	private void initContentModel() {
		switch (this.lvlNumber) {
		    case 1: readMapAndGenerateLevel(LevelDataModel.getLevel1());
		    break;
		    case 2: readMapAndGenerateLevel(LevelDataModel.getLevel2());
		    break;
		    case 3: readMapAndGenerateLevel(LevelDataModel.getLevel3());
		    break;
		    case 4: readMapAndGenerateLevel(LevelDataModel.getLevel4());
		    break;
		    case 5: readMapAndGenerateLevel(LevelDataModel.getLevel5());
		    break;
		    case 6: readMapAndGenerateLevel(LevelDataModel.getLevel6());
		    break;
		}
	}

	/**
	  * this method generate the level from top to bottom
	  * 
	  * @param levelMap
	  * 
	  */
	private void readMapAndGenerateLevel(String[] levelMap) {
		this.lvlHeight = levelMap.length;
		
		for (int i = 1; i < levelMap.length; i++) {//Start from the second line because the first is always to let empty or for setting the boss spawn position.
            String line = levelMap[i];
            for (int j = 0; j < line.length(); j++) {
                switch (line.charAt(j)) {
                    case '0':	//let empty chunk
                        break;
                    case '1': //spawn platform chunk
                    	PlatformModel platform = new PlatformModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT);
                    	platform.getHitBox().manualHitBoxMovement(j*CHUNK_WIDTH, j*CHUNK_WIDTH + 540, i*CHUNCK_HEIGHT + 20, i*CHUNCK_HEIGHT + 100);
                    	staticObjectsInSceneModels.add(platform);
                        break;
                    case '2': //spawn bonus objects, not implemented yet
                    	 break;
                    case '3': switch(this.lvlType){ //spawn walking enemy chunk
            		              case 1: standardEnemyModels.add(new HellWalkingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
    		                      break;
    		                      case 2: standardEnemyModels.add(new PurgatoryWalkingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
	                              break;
    		                      case 3: standardEnemyModels.add(new ParadiseWalkingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
	                              break;
    	                      }
                    	      break;
                    case '4': switch(this.lvlType){ //spawn shooting enemy chunk
		                          case 1: standardEnemyModels.add(new HellShootingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 2: standardEnemyModels.add(new PurgatoryShootingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 3: standardEnemyModels.add(new ParadiseShootingEnemyModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                              }
      	                      break;
                    case '5': switch(this.lvlType){ //spawn shooting enemy chunk
                                  case 1: standardEnemyModels.add(new HellWalkingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 2: standardEnemyModels.add(new PurgatoryWalkingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 3: standardEnemyModels.add(new ParadiseWalkingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                              }
                              break;
                    case '6': switch(this.lvlType){ //spawn shooting enemy chunk
                                  case 1: standardEnemyModels.add(new HellShootingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 2: standardEnemyModels.add(new PurgatoryShootingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                                  case 3: standardEnemyModels.add(new ParadiseShootingMiniBossModel(j*CHUNK_WIDTH,i*CHUNCK_HEIGHT));
                                  break;
                              }
                              break;
                    case '7': switch(this.lvlType) {
                              case 1: this.luciferBasicModel = new LuciferModel(j*CHUNK_WIDTH, i*CHUNCK_HEIGHT);
                              break;
                              case 2: this.luciferBasicModel = new LuciferModel(j*CHUNK_WIDTH, i*CHUNCK_HEIGHT);
                              break;
                              case 3: this.luciferBasicModel = new LuciferFlyModel(j*CHUNK_WIDTH, i*CHUNCK_HEIGHT);
                              break;
                              }
                    	      break;
                }
            }
        }
	}

	//Getters&Setters:
	public AnimationTimer getGameLoop() {
		return gameLoop;
	}

	public List<StandardEnemyModel> getStandardEnemyModels() {
		return standardEnemyModels;
	}

	public List<GameObjectModel> getStaticObjectsInSceneModels() {
		return staticObjectsInSceneModels;
	}

	public void setGameLoop(AnimationTimer gameLoop) {
		this.gameLoop = gameLoop;
	}

	public BackgroundPatternModel getBackgroundPatternModel() {
		return backgroundPatternModel;
	}

	public LuciferBasicModel getLuciferBasicModel() {
		return luciferBasicModel;
	}

	public int getLvlNumber() {
		return lvlNumber;
	}

	public int getLvlType() {
		return lvlType;
	}

	public int getLvlHeight() {
		return lvlHeight;
	}
	
}
