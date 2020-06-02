package ala.controllers;

import ala.models.CurrentLevelModel;
import ala.models.NormalPurgatoryLevelGeneratorModel;
import ala.models.SoundModel;
import ala.views.NormalPurgatoryLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class NormalPurgatoryLevelGeneratorController extends LevelGeneratorPatternController {
	//Attributes:
	NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel;
	NormalPurgatoryLevelGeneratorView normalPurgatoryLevelGeneratorView;
	
	//Constructor:
    public NormalPurgatoryLevelGeneratorController(NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel, NormalPurgatoryLevelGeneratorView normalPurgatoryLevelGeneratorView) {
    	super( normalPurgatoryLevelGeneratorModel, normalPurgatoryLevelGeneratorView);

    	this.normalPurgatoryLevelGeneratorModel = normalPurgatoryLevelGeneratorModel;
    	this.normalPurgatoryLevelGeneratorView = normalPurgatoryLevelGeneratorView;
    }
    
    //Getters&Setters:
    public NormalPurgatoryLevelGeneratorModel getNormalPurgatoryLevelGeneratorModel() {
		return normalPurgatoryLevelGeneratorModel;
	}

	public NormalPurgatoryLevelGeneratorView getNormalPurgatoryLevelGeneratorView() {
		return normalPurgatoryLevelGeneratorView;
	}

	//Methods:
	public  void createGameLoop() {
		this.normalPurgatoryLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
     	     
   	        @Override
   	        public void handle(long l) {
		    // move GameObjects internally and on Screen
		    moveObjectsInScene();
		    
		    //Updates lucifer and Cerbero internal and on screen position and variables:
		    // get keyboard input for: horizontal and jump movements
		    
        	((LuciferController)getLuciferBasicController()).moveLucifer( normalPurgatoryLevelGeneratorView.getInputManager().isMovingLeft(), normalPurgatoryLevelGeneratorView.getInputManager().isMovingRight(), normalPurgatoryLevelGeneratorView.getInputManager().isJumping());
        	((LuciferController)getLuciferBasicController()).getLuciferModel().jumpManager();
        	((LuciferController)getLuciferBasicController()).luciferAttack(getDynamicObjectsInScene(), normalPurgatoryLevelGeneratorView.getInputManager().isUsingMeleeAttack(), normalPurgatoryLevelGeneratorView.getInputManager().isUsingRangedAttack(), normalPurgatoryLevelGeneratorView.getInputManager().isUsingFinalAttack());
        	((LuciferController)getLuciferBasicController()).exitLevel(normalPurgatoryLevelGeneratorView.getInputManager().isExitingLevel());
        	((LuciferController)getLuciferBasicController()).updateLuciferData();
        	((LuciferController)getLuciferBasicController()).getDynamicGameObjectModel().move();
        	((LuciferController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
	        
	        //Enemy fire test
	        enemiesAttack();
	        
			// check GameObjects visibility
			// remove every GameObjects that's not visible anymore
			removeGameObjectsIfNotVisible();
			   
			//Check collisions between all the objects into objectInScene list.
			checkAliveObjectInSceneCollisions();
			checkLuciferCollisions();
			
		     //Update and show debug info:
			 normalPurgatoryLevelGeneratorModel.getDebugInformations().calculateFPS();
			 normalPurgatoryLevelGeneratorView.getDebugLabel().setText("FPS: " + normalPurgatoryLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
             
			//unlock next level if Lucifer arrive at the top
			 if(getLuciferBasicController().getLuciferBasicModel().getY() == normalPurgatoryLevelGeneratorView.getLUCIFER_LAYER().getLayoutY()+200) {
				 normalPurgatoryLevelGeneratorModel.getGameLoop().stop();
				 normalPurgatoryLevelGeneratorView.backToMenuScene();
				 SoundModel.menuMusic();
				 CurrentLevelModel.setCurrentLevel(3);
				 CurrentLevelModel.unlock();
			 }
			 
			 if(!getLuciferBasicController().getLuciferBasicModel().isAlive()) {
				 normalPurgatoryLevelGeneratorModel.setDeathAnimationCounter(normalPurgatoryLevelGeneratorModel.getDeathAnimationCounter() + 1);
				 if( normalPurgatoryLevelGeneratorModel.getDeathAnimationCounter() == 120) {
					 normalPurgatoryLevelGeneratorModel.getGameLoop().stop();
					 SoundModel.menuMusic();
					 normalPurgatoryLevelGeneratorView.backToMenuScene();
				 }
			 }
         }
   	        
   	});
	        
		normalPurgatoryLevelGeneratorModel.getGameLoop().start();
	}
	
	//The following methods are used in the CreateGameLoop method.
	public void moveObjectsInScene() {
        // move GameObjects internally
		for(DynamicGameObjectController dynamicGameObjectController: getDynamicObjectsInScene()) {
		    dynamicGameObjectController.getDynamicGameObjectModel().move();
		}

		// move GameObjects on screen
		for(DynamicGameObjectController dynamicGameObjectController: getDynamicObjectsInScene() ) {
			if(dynamicGameObjectController.getDynamicGameObjectModel().getType() != 8) {
				dynamicGameObjectController.getDynamicGameObjectView().getImageView().relocate( dynamicGameObjectController.getGameObjectModel().getX(), dynamicGameObjectController.getGameObjectModel().getY());
			}
		}
        
		// move GameObjects internally
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene()) {
			((StandardEnemyController)gameObjectAliveController).death();
			((StandardEnemyController)gameObjectAliveController).getStandardEnemyModel().checkRanged(this.getLuciferBasicController().getLuciferBasicModel().getY());
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 3) {
		    	((PurgatoryWalkingEnemyController)gameObjectAliveController).moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 5) {
		    	((PurgatoryWalkingMiniBossController)gameObjectAliveController).moveEnemy();
		    }
		    gameObjectAliveController.getDynamicGameObjectModel().move();
		}

		// move GameObjects on screen
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene() ) {
			gameObjectAliveController.getDynamicGameObjectView().getImageView().relocate( gameObjectAliveController.getGameObjectModel().getX(), gameObjectAliveController.getGameObjectModel().getY());
		}
	}
	
	public void enemiesAttack() {
		for(GameObjectAliveController gameObjectAliveController: getAliveCharactersInScene()) {
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 4) {
		    	((PurgatoryShootingEnemyController)gameObjectAliveController).fire(this.getLuciferBasicController().getLuciferBasicModel().getX(), this.getLuciferBasicController().getLuciferBasicModel().getY());
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 6) {
		    	((PurgatoryShootingEnemyController)gameObjectAliveController).fire(this.getLuciferBasicController().getLuciferBasicModel().getX(), this.getLuciferBasicController().getLuciferBasicModel().getY());
		    }
		}
	}
}
