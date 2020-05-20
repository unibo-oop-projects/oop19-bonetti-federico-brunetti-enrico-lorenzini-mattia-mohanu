package ala.controllers;

import ala.models.BossHellLevelGeneratorModel;
import ala.models.BossParadiseLevelGeneratorModel;
import ala.views.BossHellLevelGeneratorView;
import ala.views.BossParadiseLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class BossParadiseLevelGeneratorController extends NormalParadiseLevelGeneratorController {
	//Attributes:
	private BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel;
	private BossParadiseLevelGeneratorView bossParadiseLevelGeneratorView;
	
    //Here ci va il controller di Michi:	
	
	//Constructor:
	public BossParadiseLevelGeneratorController(BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel, BossParadiseLevelGeneratorView bossParadiseLevelGeneratorView) {
		super(bossParadiseLevelGeneratorModel, bossParadiseLevelGeneratorView);

		this.bossParadiseLevelGeneratorModel = bossParadiseLevelGeneratorModel;
		this.bossParadiseLevelGeneratorView = bossParadiseLevelGeneratorView;

		//Inizialize Michi controller and add his attacks to the dynamic object list: 
	}
	
    //Getters & Setters:
	//Here the getters and setters of Michi
	

	//Methods:
	public void createGameLoop() {
		this.bossParadiseLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
      	     
   	        @Override
   	        public void handle(long l) {
   			    // move GameObjects internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates lucifer and Cerbero internal and on screen position and variables:
   			    // get keyboard input for: horizontal and jump movements
   			    
   	        	getLuciferFlyController().luciferMoveFly(bossParadiseLevelGeneratorView.getInputManager().isMovingLeft(), bossParadiseLevelGeneratorView.getInputManager().isMovingRight());
   	        	getLuciferFlyController().luciferAttackFly(getDynamicObjectsInScene(), bossParadiseLevelGeneratorView.getInputManager().isUsingMeleeAttack(), bossParadiseLevelGeneratorView.getInputManager().isUsingRangedAttack(), bossParadiseLevelGeneratorView.getInputManager().isUsingFinalAttack());
   	        	getLuciferFlyController().updateLuciferData();
   	        	getLuciferFlyController().getDynamicGameObjectModel().move();
   	        	getLuciferFlyController().getDynamicGameObjectView().updateUI();
		        
		        //Enemy fire test
		        enemiesAttack();
		        
   			    //Update the positions of all Michi components also of itself.
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkMicheleCollisions(micheleController);
   				checkLuciferCollisions(micheleController);
   				
   			     //Update and show debug info:
   				 bossParadiseLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossParadiseLevelGeneratorView.getDebugLabel().setText("FPS: " + bossParadiseLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getMicheleController().getCerberoModel().getFirstHead().isAlive() || !getLuciferFlyController().getLuciferBasicModel().isAlive()) {
					 bossParadiseLevelGeneratorModel.setDeathAnimationCounter(bossParadiseLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 if( bossParadiseLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossParadiseLevelGeneratorModel.getGameLoop().stop();
						 bossParadiseLevelGeneratorView.backToMenuScene();
					 }
				 }
   	         }
   	        
   	});
	        
		bossParadiseLevelGeneratorModel.getGameLoop().start();
	        
	}
}
