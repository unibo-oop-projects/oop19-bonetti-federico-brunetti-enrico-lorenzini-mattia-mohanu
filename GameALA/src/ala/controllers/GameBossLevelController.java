package ala.controllers;

import ala.models.GameBossLevelModel;
import ala.views.GameBossLevelView;
import javafx.animation.AnimationTimer;

public class GameBossLevelController extends GameLevelController{//FARE CLASSE PADRE CHE UNISCA I TRATTI COMUNI DI GAMEBOSSLEVELCONTROLLER E GAMELEVELCONTROLLER.

	//Attributes:
	private CerberoController cerberoController;//private GameObjectBossController gameObjectBossController; SHOULD USE THIS!
	
	
	//Constructor:
	public GameBossLevelController(GameBossLevelModel gameBossLevelModel, GameBossLevelView gameBossLevelView) {
		super(gameBossLevelModel, gameBossLevelView);

		this.cerberoController = new CerberoController(gameBossLevelModel.getCerberoModel(), gameBossLevelView.getCerberoView(),new FireBallController(gameBossLevelModel.getCerberoModel().getFireBallModel(), gameBossLevelView.getCerberoView().getFireBallView()),new FireRainController(gameBossLevelModel.getCerberoModel().getFireRainModel(), gameBossLevelView.getCerberoView().getFireRainView()), this.getDynamicObjectsInScene());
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
   			    cerberoController.checkPosition();//Check the position of cerbero the fireball and the firerain
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkCerberoCollisions(cerberoController);
   				checkLuciferCollisions(cerberoController);
   				
   			     //Update and show debug info:
   				 getGameLevelModel().getDebugInformations().calculateFPS();
		         getGameLevelView().getDebugLabel().setText("FPS: " + getGameLevelModel().getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getCerberoController().getCerberoModel().getFirstHead().isAlive() || !getLuciferController().getLuciferModel().isAlive()) {
					 getGameLevelModel().setDeathAnimationCounter(getGameLevelModel().getDeathAnimationCounter() + 1);
					 if( getGameLevelModel().getDeathAnimationCounter() == 120) {
						 getGameLevelModel().getGameLoop().stop();
						 getGameLevelView().backToMenuScene();
					 }
				 }
   	         }
   	        
   	});
	        
		getGameLevelModel().getGameLoop().start();
	        
	}

}

