package ala.controllers;

import java.util.Iterator;

import ala.models.BossHellLevelGeneratorModel;
import ala.models.CurrentLevelModel;
import ala.models.LuciferModel;
import ala.models.SoundModel;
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
   				checkCerberoCollisions();
   				checkLuciferCollisions();
   				
   			     //Update and show debug info:
   				 bossHellLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossHellLevelGeneratorView.getDebugLabel().setText("FPS: " + bossHellLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	              
				 if(!getCerberoController().getCerberoModel().getFirstHead().isAlive() || !getLuciferController().getLuciferModel().isAlive()) {
					 bossHellLevelGeneratorModel.setDeathAnimationCounter(bossHellLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 if( bossHellLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossHellLevelGeneratorModel.getGameLoop().stop();
						 if (getLuciferController().getLuciferBasicModel().isAlive()) {
							 CurrentLevelModel.setCurrentLevel(2);
							 CurrentLevelModel.unlock();
							 }
						 SoundModel.menuMusic();
						 bossHellLevelGeneratorView.backToMenuScene();
					 }
				 }
   	         }
   	        
   	});
	        
		bossHellLevelGeneratorModel.getGameLoop().start();
	        
	}

	//Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects and Bosses:
	public void checkLuciferCollisions() {
			       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
			       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
			       while( iterOnAliveHittedObjects.hasNext()) {
				    //Search for collisions with static objects in scene.
			    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
					     if( getLuciferController().getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
					    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferController().getGameObjectModel().getType());
						    
					    	 getLuciferController().gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
					     }
					    	 
				   }
			 
				   //menage the collsionos between 2 attacks.
				   //Search for collisions with dynamic objects in scene.
				   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
				   while(iterOnDynamicObjects.hasNext()) {
					    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
				    	if( getLuciferController().getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && getLuciferController().getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
						    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferController().getGameObjectModel().getType());
						    	 if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	 //The alive object get damage
						    		     getLuciferController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    		     //The dynamic object is deleted
							    		 iterOnDynamicObjects.remove();
							    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
							    	}
						    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "CerberoFireBall") {//This will be Boss Attack if we don't find a way to guve the power of creation at the bosses.
						    		//The alive object get damage
						    		 getLuciferController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
						    	 }
						    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "Arrow") {
						    		//The alive object get damage
						    		 getLuciferController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	 }
						    	
						 }
						    	 
						     
				    }
				    
				    //Search for collisions with static objects in scene.
				    Iterator<GameObjectController> iterOnStaticObjects = getStaticObjectsInScene().iterator();
				    while(iterOnStaticObjects.hasNext()) {
				    	 GameObjectController staticObjectHitted = iterOnDynamicObjects.next();
					     if( getLuciferController().getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
					    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferController().getGameObjectModel().getType());
					    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	//block lucifer Y if he is on a new platform.
									if(this.getLuciferController().getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
						    			 this.getLuciferController().getLuciferModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
						    		 }
						    	}
					     }
				    }
				    
				    //check the collisions with Lucifer:
				    //Search for collisions with static objects in scene.
				     if( getLuciferController().getGameObjectModel().getHitBox().checkCollision(cerberoController.getImportantHeadController().getGameObjectModel().getHitBox()) && cerberoController.getImportantHeadController().getGameObjectAliveModel().isAlive()) { 
				    	 System.out.println(getLuciferController().getGameObjectModel().getType() + "Is Hit by " + cerberoController.getImportantHeadController().getGameObjectModel().getType());
					    
				    	 getLuciferController().gettingDamaged(cerberoController.getImportantHeadController().getGameObjectModel().getDamageOnContact());
				     }
	}
		     
	//Collisions between Cerbero and Other In Scene entities:
	public void checkCerberoCollisions() {
		       //check the collisions with Lucifer:
			    //Search for collisions with static objects in scene.
			     if( cerberoController.getImportantHeadController().getGameObjectModel().getHitBox().checkCollision(getLuciferController().getGameObjectModel().getHitBox()) && getLuciferController().getGameObjectAliveModel().isAlive()) { 
			    	 System.out.println(getLuciferController().getGameObjectModel().getType() + "Is Hit by " + cerberoController.getImportantHeadController().getGameObjectModel().getType());
				    
			    	 cerberoController.gettingDamaged(getLuciferController().getGameObjectModel().getDamageOnContact());
			     }
				    	 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( cerberoController.getImportantHeadController().getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && cerberoController.getImportantHeadController().getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
					    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + cerberoController.getImportantHeadController().getGameObjectModel().getType());
					    	    if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	 //The alive object get damage
					    		     cerberoController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	}
					    	
					 }
					    	 
					     
			    }
	     }
}

