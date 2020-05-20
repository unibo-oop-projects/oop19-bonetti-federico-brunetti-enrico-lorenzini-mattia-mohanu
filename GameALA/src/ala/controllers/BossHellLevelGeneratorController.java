package ala.controllers;

import ala.models.BossHellLevelGeneratorModel;
import ala.views.BossHellLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class BossHellLevelGeneratorController extends NormalHellLevelGeneratorController{//FARE CLASSE PADRE CHE UNISCA I TRATTI COMUNI DI GAMEBOSSLEVELCONTROLLER E GAMELEVELCONTROLLER.

	//Attributes:
	private BossHellLevelGeneratorModel bossHellLevelGeneratorModel;
	private BossHellLevelGeneratorView bossHellLevelGeneratorView;
	
	private CerberoController cerberoController;//private GameObjectBossController gameObjectBossController; SHOULD USE THIS!
	
	
	//Constructor:
	public BossHellLevelGeneratorController(BossHellLevelGeneratorModel bossHellLevelGeneratorModel, BossHellLevelGeneratorView bossHellLevelGeneratorView) {
		super(bossHellLevelGeneratorModel, bossHellLevelGeneratorView);

		this.bossHellLevelGeneratorModel = bossHellLevelGeneratorModel;
		this.bossHellLevelGeneratorView = bossHellLevelGeneratorView;

		this.cerberoController = new CerberoController(bossHellLevelGeneratorModel.getCerberoModel(), bossHellLevelGeneratorView.getCerberoView(), this.getDynamicObjectsInScene());
		getDynamicObjectsInScene().add(this.cerberoController.getFireBallController());
		getDynamicObjectsInScene().add(this.cerberoController.getFireRainController().getFireBallControllerA());
		getDynamicObjectsInScene().add(this.cerberoController.getFireRainController().getFireBallControllerB());
		getDynamicObjectsInScene().add(this.cerberoController.getFireRainController().getFireBallControllerC());
	}
	
    //Getters & Setters:
	public CerberoController getCerberoController() {
		return this.cerberoController;
	}

	public void setCerberoController(CerberoController cerberoController) {
		this.cerberoController = cerberoController;//!PROBLEM! if we pass a general parent class instead of the specific boss we can't call specific boss methods.
	
	}
	

	//Methods:
	public void createGameLoop() {
		this.bossHellLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
      	     
   	        @Override
   	        public void handle(long l) {
   			    // move GameObjects internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates lucifer and Cerbero internal and on screen position and variables:
   			    // get keyboard input for: horizontal and jump movements
   			    
   	        	getLuciferController().moveLucifer(bossHellLevelGeneratorView.getInputManager().isMovingLeft(), bossHellLevelGeneratorView.getInputManager().isMovingRight(), bossHellLevelGeneratorView.getInputManager().isJumping());
   	        	getLuciferController().getLuciferModel().jumpManager();
   	        	getLuciferController().luciferAttack(getDynamicObjectsInScene(), bossHellLevelGeneratorView.getInputManager().isUsingMeleeAttack(), bossHellLevelGeneratorView.getInputManager().isUsingRangedAttack(), bossHellLevelGeneratorView.getInputManager().isUsingFinalAttack());
   	        	getLuciferController().updateLuciferData();
   	        	getLuciferController().getDynamicGameObjectModel().move();
		        getLuciferController().getDynamicGameObjectView().updateUI();
		        
		        //Enemy fire test
		        enemiesAttack();
		        
   			    //Update the positions of all cerbero components.
   			    cerberoController.checkPosition();//Check the position of cerbero the fireball and the firerain
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkCerberoCollisions(cerberoController);
   				checkLuciferCollisions(cerberoController);
   				
   			     //Update and show debug info:
   				 bossHellLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossHellLevelGeneratorView.getDebugLabel().setText("FPS: " + bossHellLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getCerberoController().getCerberoModel().getFirstHead().isAlive() || !getLuciferController().getLuciferModel().isAlive()) {
					 bossHellLevelGeneratorModel.setDeathAnimationCounter(bossHellLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 if( bossHellLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossHellLevelGeneratorModel.getGameLoop().stop();
						 bossHellLevelGeneratorView.backToMenuScene();
					 }
				 }
   	         }
   	        
   	});
	        
		bossHellLevelGeneratorModel.getGameLoop().start();
	        
	}

}

