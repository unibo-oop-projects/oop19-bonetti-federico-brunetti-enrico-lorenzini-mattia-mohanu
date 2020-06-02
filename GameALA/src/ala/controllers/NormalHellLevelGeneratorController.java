package ala.controllers;

import ala.models.CurrentLevelModel;
import ala.models.NormalHellLevelGeneratorModel;
import ala.models.SoundModel;
import ala.views.NormalHellLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class NormalHellLevelGeneratorController extends LevelGeneratorPatternController{
	//Attributes:
	NormalHellLevelGeneratorModel normalHellLevelGeneratorModel;
	NormalHellLevelGeneratorView normalHellLevelGeneratorView;
	
    public NormalHellLevelGeneratorController(NormalHellLevelGeneratorModel normalHellLevelGeneratorModel, NormalHellLevelGeneratorView normalHellLevelGeneratorView) {
    	super(normalHellLevelGeneratorModel, normalHellLevelGeneratorView);
    	
    	this.normalHellLevelGeneratorModel = normalHellLevelGeneratorModel;
    	this.normalHellLevelGeneratorView = normalHellLevelGeneratorView;
    }
    
    //Getters&Setters:
	public NormalHellLevelGeneratorModel getNormalHellLevelGeneratorModel() {
		return normalHellLevelGeneratorModel;
	}

	public NormalHellLevelGeneratorView getNormalHellLevelGeneratorView() {
		return normalHellLevelGeneratorView;
	}

    
	//Methods:
	public  void createGameLoop() {

		this.normalHellLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
     	     
   	        @Override
   	        public void handle(long l) {
		    // move GameObjects internally and on Screen
		    moveObjectsInScene();
		    
		    //Updates lucifer and Cerbero internal and on screen position and variables:
		    // get keyboard input for: horizontal and jump movements
		    
        	((LuciferController)getLuciferBasicController()).moveLucifer( normalHellLevelGeneratorView.getInputManager().isMovingLeft(), normalHellLevelGeneratorView.getInputManager().isMovingRight(), normalHellLevelGeneratorView.getInputManager().isJumping());
        	((LuciferController)getLuciferBasicController()).getLuciferModel().jumpManager();
        	((LuciferController)getLuciferBasicController()).luciferAttack(getDynamicObjectsInScene(), normalHellLevelGeneratorView.getInputManager().isUsingMeleeAttack(), normalHellLevelGeneratorView.getInputManager().isUsingRangedAttack(), normalHellLevelGeneratorView.getInputManager().isUsingFinalAttack());
        	((LuciferController)getLuciferBasicController()).exitLevel(normalHellLevelGeneratorView.getInputManager().isExitingLevel());
        	((LuciferController)getLuciferBasicController()).updateLuciferData();
        	((LuciferController)getLuciferBasicController()).getDynamicGameObjectModel().move();
        	((LuciferController)getLuciferBasicController()).getDynamicGameObjectView().updateUI();
        	
        	//Move Camera:
        	normalHellLevelGeneratorView.moveCamera(getLuciferBasicController().getLuciferBasicModel());
	        
	        //Enemy fire test
	        enemiesAttack();
	        
			// check GameObjects visibility
			// remove every GameObjects that's not visible anymore
			removeGameObjectsIfNotVisible();
			   
			//Check collisions between all the objects into objectInScene list.
			checkAliveObjectInSceneCollisions();
			
			
		     //Update and show debug info:
			 normalHellLevelGeneratorModel.getDebugInformations().calculateFPS();
			 normalHellLevelGeneratorView.getDebugLabel().setText("FPS: " + normalHellLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
               
			 //Exit Level
			 
			
			 
			 //unlock next level if Lucifer arrive at the top
			 if(getLuciferBasicController().getLuciferBasicModel().getY()==normalHellLevelGeneratorView.getLUCIFER_LAYER().getLayoutY()+200) {
				 normalHellLevelGeneratorModel.getGameLoop().stop();
				 SoundModel.menuMusic();
				 normalHellLevelGeneratorView.backToMenuScene();
				 CurrentLevelModel.setCurrentLevel(1);
				 CurrentLevelModel.unlock();

			 }
			 
	        checkLuciferCollisions();
			 
			 if(!((LuciferController)getLuciferBasicController()).getLuciferModel().isAlive()) {
				 normalHellLevelGeneratorModel.setDeathAnimationCounter(normalHellLevelGeneratorModel.getDeathAnimationCounter() + 1);
				 if( normalHellLevelGeneratorModel.getDeathAnimationCounter() == 120) {
					 normalHellLevelGeneratorModel.getGameLoop().stop();
					 SoundModel.menuMusic();
					 normalHellLevelGeneratorView.backToMenuScene();
				 }
			 }
         }
   	        
   	});
	        
		normalHellLevelGeneratorModel.getGameLoop().start();
	}
	
	//Methods:
	//The following methods are used in the CreateGameLoop method.
	public void moveObjectsInScene() {
        // move attacks GameObjects internally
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
		    	((HellWalkingEnemyController)gameObjectAliveController).moveEnemy();
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 5) {
		    	((HellWalkingMiniBossController)gameObjectAliveController).moveEnemy();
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
		    	((HellShootingEnemyController)gameObjectAliveController).fire(getLuciferBasicController().getLuciferBasicModel().getX(), getLuciferBasicController().getLuciferBasicModel().getY() );
		    }
		    if(gameObjectAliveController.getDynamicGameObjectModel().getType() == 6) {
		    	((HellShootingMiniBossController)gameObjectAliveController).fire(getLuciferBasicController().getLuciferBasicModel().getX(), getLuciferBasicController().getLuciferBasicModel().getY() );
		    }
		}
	}
}
