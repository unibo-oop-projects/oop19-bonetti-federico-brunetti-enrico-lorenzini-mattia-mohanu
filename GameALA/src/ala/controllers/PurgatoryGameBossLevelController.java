package ala.controllers;

import ala.models.PurgatoryGameBossLevelModel;
import ala.views.PurgatoryGameBossLevelView;
import javafx.animation.AnimationTimer;

public class PurgatoryGameBossLevelController extends GameLevelController{
	//Attributes:
	
	//Constructor:
	public PurgatoryGameBossLevelController(PurgatoryGameBossLevelModel purgatoryGameBossLevelModel, PurgatoryGameBossLevelView purgatoryGameBossLevelView) {
		super(purgatoryGameBossLevelModel, purgatoryGameBossLevelView);

	}
	
    //Getters & Setters:
	

	//Methods:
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
		        
   			    //Update the positions of all cerbero components.
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				
   			     //Update and show debug info:
   				 getGameLevelModel().getDebugInformations().calculateFPS();
		         getGameLevelView().getDebugLabel().setText("FPS: " + getGameLevelModel().getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
   	         }
   	        
   	});
	        
		getGameLevelModel().getGameLoop().start();
	        
	}
}
