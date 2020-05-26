package ala.controllers;

import java.util.Iterator;

import ala.models.BossParadiseLevelGeneratorModel;
import ala.models.CurrentLevelModel;
import ala.models.LuciferModel;
import ala.views.BossParadiseLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class BossParadiseLevelGeneratorController extends NormalParadiseLevelGeneratorController {
	//Attributes:
	private BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel;
	private BossParadiseLevelGeneratorView bossParadiseLevelGeneratorView;

	private MicheleController micheleController;
	
	//Constructor:
	public BossParadiseLevelGeneratorController(BossParadiseLevelGeneratorModel bossParadiseLevelGeneratorModel, BossParadiseLevelGeneratorView bossParadiseLevelGeneratorView) {
		super(bossParadiseLevelGeneratorModel, bossParadiseLevelGeneratorView);

		this.bossParadiseLevelGeneratorModel = bossParadiseLevelGeneratorModel;
		this.bossParadiseLevelGeneratorView = bossParadiseLevelGeneratorView;

		this.micheleController = new MicheleController(bossParadiseLevelGeneratorModel.getMicheleModel(), bossParadiseLevelGeneratorView.getMicheleView(), getDynamicObjectsInScene());
		this.getDynamicObjectsInScene().add(micheleController.getFireBallController());
	}
	
    //Getters & Setters:

	public MicheleController getMicheleController() {
		return micheleController;
	}
	

	//Methods:
	public void createGameLoop(CurrentLevelModel level) {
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
		        getMicheleController().checkPosition();
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkMicheleCollisions();
   				checkLuciferCollisions();
   				
   			     //Update and show debug info:
   				 bossParadiseLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossParadiseLevelGeneratorView.getDebugLabel().setText("FPS: " + bossParadiseLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getMicheleController().getMicheleModel().isAlive() || !getLuciferFlyController().getLuciferBasicModel().isAlive()) {
					 bossParadiseLevelGeneratorModel.setDeathAnimationCounter(bossParadiseLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 if( bossParadiseLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossParadiseLevelGeneratorModel.getGameLoop().stop();
						 if (getLuciferFlyController().getLuciferBasicModel().isAlive()) {
								level.setCurrentLevel(6);
								level.unlock();
							 }
						 bossParadiseLevelGeneratorView.backToMenuScene();
					 }
				 }
   	         }
   	        
   	});
	        
		bossParadiseLevelGeneratorModel.getGameLoop().start();
	        
	}
	
	//Collisions between Cerbero and Other In Scene entities:
	public void checkMicheleCollisions() {
		       //check the collisions with Lucifer:
			    //Search for collisions with static objects in scene.
			     if( micheleController.getGameObjectModel().getHitBox().checkCollision(getLuciferFlyController().getGameObjectModel().getHitBox()) && getLuciferFlyController().getGameObjectAliveModel().isAlive()) { 
			    	 System.out.println(getLuciferFlyController().getGameObjectModel().getType() + "Is Hit by " + micheleController.getGameObjectModel().getType());
				    
			    	 micheleController.gettingDamaged(getLuciferFlyController().getGameObjectModel().getDamageOnContact());
			     }
				    	 
			   //menage the collsionos between 2 attacks.
			   //Search for collisions with dynamic objects in scene.
			   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
			   while(iterOnDynamicObjects.hasNext()) {
				    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
			    	if( micheleController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && micheleController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
					    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + micheleController.getGameObjectModel().getType());
					    	    if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
						    	{
					    		 	 //The alive object get damage
					    	    	micheleController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
					    		     //The dynamic object is deleted
						    		 iterOnDynamicObjects.remove();
						    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
						    	}
					    	
					 }
					    	 
					     
			    }
	     }
	
	//Collisions between Lucifer and Other enemies , staticObjects or Dynamic objects and Bosses:
		public void checkLuciferCollisions() {
				       //check the collisions between all the GameObjects in the list objectInscene and them whit Lucifer, these collisions will be always in all levels.
				       Iterator<GameObjectAliveController> iterOnAliveHittedObjects = getAliveCharactersInScene().iterator();
				       while( iterOnAliveHittedObjects.hasNext()) {
					    //Search for collisions with static objects in scene.
				    	     GameObjectAliveController aliveCharacterHitted = iterOnAliveHittedObjects.next();
						     if( getLuciferFlyController().getGameObjectModel().getHitBox().checkCollision(aliveCharacterHitted.getGameObjectModel().getHitBox()) && aliveCharacterHitted.getGameObjectAliveModel().isAlive()) { 
						    	 System.out.println(aliveCharacterHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferFlyController().getGameObjectModel().getType());
							    
						    	 getLuciferFlyController().gettingDamaged(aliveCharacterHitted.getGameObjectModel().getDamageOnContact());
						     }
						    	 
					   }
				 
					   //menage the collsionos between 2 attacks.
					   //Search for collisions with dynamic objects in scene.
					   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
					   while(iterOnDynamicObjects.hasNext()) {
						    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
					    	if( getLuciferFlyController().getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && getLuciferFlyController().getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
							    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferFlyController().getGameObjectModel().getType());
							    	 if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
								    	{
							    		 	 //The alive object get damage
							    		 	getLuciferFlyController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
							    		     //The dynamic object is deleted
								    		 iterOnDynamicObjects.remove();
								    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
								    	}
							    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "CerberoFireBall") {//This will be Boss Attack if we don't find a way to guve the power of creation at the bosses.
							    		//The alive object get damage
							    		 getLuciferFlyController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
							    	 }
							    	 else if(dynamicObjectHitted.getGameObjectModel().getType() == "Arrow") {
							    		//The alive object get damage
							    		 getLuciferFlyController().gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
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
						     if( getLuciferFlyController().getGameObjectModel().getHitBox().checkCollision(staticObjectHitted.getGameObjectModel().getHitBox())) { 
						    	 System.out.println(staticObjectHitted.getGameObjectModel().getType() + "Is Hit by " + getLuciferFlyController().getGameObjectModel().getType());
						    	 if(staticObjectHitted.getGameObjectModel().getType() == "Platform")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
							    	{
						    		 	//block lucifer Y if he is on a new platform.
										if(this.getLuciferFlyController().getGameObjectModel().getY() <= staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight()) {
							    			 this.getLuciferFlyController().getLuciferBasicModel().setY(staticObjectHitted.getGameObjectModel().getY() - LuciferModel.getLuciferHeight());
							    		 }
							    	}
						     }
					    }
					    
					    //check the collisions with Lucifer:
					    //Search for collisions with static objects in scene.
					     if( getLuciferFlyController().getGameObjectModel().getHitBox().checkCollision(micheleController.getGameObjectModel().getHitBox()) && micheleController.getGameObjectAliveModel().isAlive()) { 
					    	 System.out.println(getLuciferFlyController().getGameObjectModel().getType() + "Is Hit by " + micheleController.getGameObjectModel().getType());
						    
					    	 getLuciferFlyController().gettingDamaged(micheleController.getGameObjectModel().getDamageOnContact());
					     }
		}

	
}
