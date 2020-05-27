package ala.controllers;

import java.util.Iterator;

import ala.models.BossPurgatoryLevelGeneratorModel;
import ala.models.CurrentLevelModel;
import ala.models.LuciferModel;
import ala.views.BossPurgatoryLevelGeneratorView;
import javafx.animation.AnimationTimer;

public class BossPurgatoryLevelGeneratorController extends NormalPurgatoryLevelGeneratorController {
	private BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel;
	private BossPurgatoryLevelGeneratorView bossPurgatoryLevelGeneratorView;

	private CainoController cainoController;
	
	public BossPurgatoryLevelGeneratorController(BossPurgatoryLevelGeneratorModel bossPurgatoryLevelGeneratorModel, BossPurgatoryLevelGeneratorView bossPurgatoryLevelGeneratorView) {
		super(bossPurgatoryLevelGeneratorModel, bossPurgatoryLevelGeneratorView);

		this.bossPurgatoryLevelGeneratorModel = bossPurgatoryLevelGeneratorModel;
		this.bossPurgatoryLevelGeneratorView = bossPurgatoryLevelGeneratorView;

		this.cainoController = new CainoController(bossPurgatoryLevelGeneratorModel.getCainoModel(), bossPurgatoryLevelGeneratorView.getCainoView(), new FireBallController(bossPurgatoryLevelGeneratorModel.getCainoModel().getFireBallModel(), bossPurgatoryLevelGeneratorView.getCainoView().getFireBallView()), getDynamicObjectsInScene());
		//getDynamicObjectsInScene().add(cainoController.getMoonController());
		getDynamicObjectsInScene().add(cainoController.getFireBallController());
	}

	public BossPurgatoryLevelGeneratorView getBossPurgatoryLevelGeneratorView() {
		return bossPurgatoryLevelGeneratorView;
	}

	public BossPurgatoryLevelGeneratorModel getBossPurgatoryLevelGeneratorModel() {
		return bossPurgatoryLevelGeneratorModel;
	}
	
	public void createGameLoop(CurrentLevelModel level) {
		this.bossPurgatoryLevelGeneratorModel.setGameLoop(new AnimationTimer()  {
      	     
   	        @Override
   	        public void handle(long l) {
   			    // move GameObjects internally and on Screen
   			    moveObjectsInScene();
   			    
   			    //Updates lucifer and Cerbero internal and on screen position and variables:
   			    // get keyboard input for: horizontal and jump movements
   			    
   	        	getLuciferController().moveLucifer(bossPurgatoryLevelGeneratorView.getInputManager().isMovingLeft(), bossPurgatoryLevelGeneratorView.getInputManager().isMovingRight(), bossPurgatoryLevelGeneratorView.getInputManager().isJumping());
   	        	getLuciferController().getLuciferModel().jumpManager();
   	        	getLuciferController().luciferAttack(getDynamicObjectsInScene(), bossPurgatoryLevelGeneratorView.getInputManager().isUsingMeleeAttack(), bossPurgatoryLevelGeneratorView.getInputManager().isUsingRangedAttack(), bossPurgatoryLevelGeneratorView.getInputManager().isUsingFinalAttack());
   	        	getLuciferController().updateLuciferData();
   	        	getLuciferController().getDynamicGameObjectModel().move();
   	        	getLuciferController().getDynamicGameObjectView().updateUI();
		        
		        //Enemy fire test
		        enemiesAttack();
		        
   			    //Update the positions of all Michi components also of itself.
		        getCainoController().checkPosition();
   				   
   				// check GameObjects visibility
   				// remove every GameObjects that's not visible anymore
   				removeGameObjectsIfNotVisible();
   				   
   				//Check collisions between all the objects into objectInScene list.
   				checkAliveObjectInSceneCollisions();
   				checkCainoCollisions();
   				checkLuciferCollisions();
   				
   			     //Update and show debug info:
   				 bossPurgatoryLevelGeneratorModel.getDebugInformations().calculateFPS();
   				 bossPurgatoryLevelGeneratorView.getDebugLabel().setText("FPS: " + bossPurgatoryLevelGeneratorModel.getDebugInformations().getFpsCurrent());//Number of sprites current on the screen and the overall fps of the game. 
	               
				 if(!getCainoController().getCainoModel().isAlive() || !getLuciferController().getLuciferBasicModel().isAlive()) {
				 if (getLuciferController().getLuciferBasicModel().isAlive()) {
						level.setCurrentLevel(level.getCurrentLevel()+1);
					 }
					 bossPurgatoryLevelGeneratorModel.setDeathAnimationCounter(bossPurgatoryLevelGeneratorModel.getDeathAnimationCounter() + 1);
					 if( bossPurgatoryLevelGeneratorModel.getDeathAnimationCounter() == 120) {
						 bossPurgatoryLevelGeneratorModel.getGameLoop().stop();
						 if (getLuciferController().getLuciferBasicModel().isAlive()) {
								level.setCurrentLevel(4);
								level.unlock();
							 }
						 bossPurgatoryLevelGeneratorView.backToMenuScene();
					 }
				 }
   	         }
   	}); 
	        
		bossPurgatoryLevelGeneratorModel.getGameLoop().start();
	        
	}
	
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
		     if( getLuciferController().getGameObjectModel().getHitBox().checkCollision(cainoController.getGameObjectModel().getHitBox()) && cainoController.getGameObjectAliveModel().isAlive()) { 
		    	 System.out.println(getLuciferController().getGameObjectModel().getType() + "Is Hit by " + cainoController.getGameObjectModel().getType());
			    
		    	 getLuciferController().gettingDamaged(cainoController.getGameObjectModel().getDamageOnContact());
		     }
	}
  
	//Collisions between Cerbero and Other In Scene entities:
	public void checkCainoCollisions() {
	    //check the collisions with Lucifer:
		    //Search for collisions with static objects in scene.
		     if( cainoController.getGameObjectModel().getHitBox().checkCollision(getLuciferController().getGameObjectModel().getHitBox()) && getLuciferController().getGameObjectAliveModel().isAlive()) { 
		    	 System.out.println(getLuciferController().getGameObjectModel().getType() + "Is Hit by " + cainoController.getGameObjectModel().getType());
			    
		    	 cainoController.gettingDamaged(getLuciferController().getGameObjectModel().getDamageOnContact());
		     }
			    	 
		   //menage the collsionos between 2 attacks.
		   //Search for collisions with dynamic objects in scene.
		   Iterator<DynamicGameObjectController> iterOnDynamicObjects = getDynamicObjectsInScene().iterator();
		   while(iterOnDynamicObjects.hasNext()) {
			    DynamicGameObjectController dynamicObjectHitted = iterOnDynamicObjects.next();
		    	if( cainoController.getGameObjectModel().getHitBox().checkCollision(dynamicObjectHitted.getGameObjectModel().getHitBox()) && cainoController.getGameObjectView().getLayer() != dynamicObjectHitted.getGameObjectView().getLayer()){
				    	 System.out.println(dynamicObjectHitted.getGameObjectModel().getType() + "Is Hit by " + cainoController.getGameObjectModel().getType());
				    	    if(dynamicObjectHitted.getGameObjectModel().getType() == "FireBall")//FireBall will be ATTACK for including also other attacks ex. arrow of angels ecc...
					    	{
				    		 	 //The alive object get damage
				    		     cainoController.gettingDamaged(dynamicObjectHitted.getGameObjectModel().getDamageOnContact());
				    		     //The dynamic object is deleted
					    		 iterOnDynamicObjects.remove();
					    		 dynamicObjectHitted.getGameObjectView().removeFromLayer();
					    	}
				    	
				 }
				    	 
				     
		    }
	}

	public CainoController getCainoController() {
		return cainoController;
	}
}
