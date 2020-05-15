package ala.controllers;

import ala.models.GameLevelModel;
import ala.views.GameLevelView;
import javafx.animation.AnimationTimer;

public class GameNormalLevelController extends GameLevelController{
	
	//Constructor:
    public GameNormalLevelController(GameLevelModel gameLevelModel, GameLevelView gameLevelView) {
    	super( gameLevelModel, gameLevelView);
    }
    
    //Getters&Setters:
    public GameLevelModel getGameLevelModel() {
		return gameLevelModel;
	}

	public void setGameLevelModel(GameLevelModel gameLevelModel) {
		this.gameLevelModel = gameLevelModel;
	}

	public GameLevelView getGameLevelView() {
		return gameLevelView;
	}

	public void setGameLevelView(GameLevelView gameLevelView) {
		this.gameLevelView = gameLevelView;
	}
	

	public void createGameLoop() {
		this.gameLevelModel.setGameLoop(new AnimationTimer()  {
     	     
   	        @Override
   	        public void handle(long l) {
   	            // move GameObjects internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates lucifer and Cerbero internal and on screen position and variables:
   			    // get keyboard input for: horizontal and jump movements
   	        	getLuciferController().moveLucifer(getGameLevelView().getInputManager().isMovingLeft(), getGameLevelView().getInputManager().isMovingRight(), getGameLevelView().getInputManager().isJumping());
   	        	getLuciferController().getLuciferModel().jumpManager();
   	        	getLuciferController().luciferAttack(getDynamicObjectsInScene(), getGameLevelView().getInputManager().isUsingMeleeAttack(), getGameLevelView().getInputManager().isUsingRangedAttack(), getGameLevelView().getInputManager().isUsingFinalAttack());
   	        	getLuciferController().updateLuciferData();
   	        	getLuciferController().getDynamicGameObjectModel().move();
		        getLuciferController().getDynamicGameObjectView().updateUI();
		        /*
		         * These are backup row of code if the previews don't work.
   	        	// get keyboard input for: horizontal, jump and attack commands:
   	        	getLuciferController().moveLucifer(getGameLevelView().getInputManager().isMovingLeft(), getGameLevelView().getInputManager().isMovingRight(), getGameLevelView().getInputManager().isJumping());
   	        	getGameLevelModel().getLuciferModel().jumpManager();
   	        	getLuciferController().luciferAttack(getDynamicObjectsInScene(), getGameLevelView().getInputManager().isUsingMeleeAttack(), getGameLevelView().getInputManager().isUsingRangedAttack(), getGameLevelView().getInputManager().isUsingFinalAttack());
   	        	getGameLevelModel().getLuciferModel().updateCooldowns();
   			    */
   			    // move all the GameObjects in objectsInScene list internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates Lucifer internal and on screen position and variables:
		        getLuciferController().getDynamicGameObjectModel().move();
		        getLuciferController().getDynamicGameObjectView().updateUI();
		          
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   			    //Check collisions between Lucifer and all the objects into objectInScene list.
   				checkLuciferCollisions();
   				 
   			    //Update and show debug info:
		        getGameLevelModel().getDebugInformations().calculateFPS();
		        getGameLevelView().getDebugLabel().setText("FPS: " + getGameLevelView().getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
   	         }
   	});
	        
	        getGameLevelModel().getGameLoop().start();
	        
	}

	

}
