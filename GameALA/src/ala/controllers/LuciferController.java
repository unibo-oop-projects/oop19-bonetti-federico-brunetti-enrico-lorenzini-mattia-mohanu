package ala.controllers;

import java.util.List;

import ala.models.FireBallModel;
import ala.views.FireBallView;
import ala.views.LuciferBasicView;
import ala.views.LuciferView;
import ala.models.LuciferModel;

public class LuciferController extends LuciferBasicController {
	//Attributes:
    private LuciferModel luciferModel;
    private LuciferView luciferView;

    //Constructors:
	public LuciferController(LuciferModel luciferModel, LuciferView luciferView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(luciferModel, luciferView, dynamicObjectsInScene); //make this variable constants
		this.luciferModel = luciferModel;
		this.luciferView = luciferView;
	}

	//Getters&Setters:
	public LuciferModel getLuciferModel() {
		return luciferModel;
	}

	public void setLuciferModel(LuciferModel luciferModel) {
		this.luciferModel = luciferModel;
	}

	public LuciferBasicView getLuciferView() {
		return luciferView;
	}

	public void setLuciferView(LuciferView luciferView) {
		this.luciferView = luciferView;
	}
	
	//Methods:
	public void moveLucifer(boolean isLeftPressed, boolean isRightPressed, boolean isJumpPressed) {
		if(luciferModel.isAlive()) {
			if(isJumpPressed && luciferModel.getCurrentJumpHeight() == 0) {
				luciferModel.setDy(-LuciferModel.getDeltaJumpMaxVelocity());
			}
			if( isLeftPressed && !isRightPressed  && !luciferModel.checkBounds(isLeftPressed, isRightPressed)) {
				luciferModel.setDx(-luciferModel.getLuciferSpeed());
				if(luciferModel.getLastDirection() > -1) {//Change the current image only if lucifer was moving to the Right or was waiting
					luciferView.setImgLuciferWalkLeft();
					luciferModel.setLastDirection(-1);
				}
    		
			} else if( !isLeftPressed && isRightPressed && !luciferModel.checkBounds(isLeftPressed, isRightPressed)) {
				luciferModel.setDx(luciferModel.getLuciferSpeed());
				if(luciferModel.getLastDirection() < 1) {//Change the current image only if lucifer was moving to the Left or was waiting
					luciferView.setImgLuciferWalkRight();
					luciferModel.setLastDirection(1);
				}
    		
			} else {
				if(luciferModel.getLastDirection() == 1 && luciferModel.getDx() != 0) {//Change the current calm pose only if lastDirection is changed or Lucifero was moving
					luciferView.setImgLuciferCalmPosRight();
					luciferModel.setDx(0);
					luciferModel.setLastDirection(0);
				}
				
				else if(luciferModel.getLastDirection() == -1 && luciferModel.getDx() != 0) {//Change the current calm pose only if lastDirection is changed or Lucifero was moving
					luciferView.setImgLuciferCalmPosLeft();
					luciferModel.setDx(0);
					luciferModel.setLastDirection(0);
				}
				else if((!this.luciferView.luciferDirection()) && luciferModel.getAnimationCounter() >= LuciferModel.getAnimationTime()) {
					luciferView.setImgLuciferCalmPosLeft();
     			
				}else if(luciferModel.getAnimationCounter() >= LuciferModel.getAnimationTime()){
					luciferView.setImgLuciferCalmPosRight();
				}
    			
			}
		} else {
			luciferModel.setDx(0);
			luciferModel.setDy(0);
		}
		//Move lucifer Camera:
        /*double offset = luciferModel.getY() + luciferModel.getDy();

        if (offset > 360 && offset < 2160 - 360) {
            luciferView.getLayer().setLayoutY(-(offset + 640));
            System.out.println("layer spostato");
        }*/
            
	}

	public void luciferAttack(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed) {//To implements the final attack
		if(luciferModel.isAlive()) {
		if( isMeleeAttackPressed) {
    		switch(luciferModel.getLastDirection()) {//Change the current image only if lucifer was moving to the Right or was waiting
	    		case -1: luciferView.setImgLuciferScratchLeft();
	    				break;
	    		case 1: luciferView.setImgLuciferScratchRight();
	    				break;
	    		case 0: if(!this.luciferView.luciferDirection()) {
	    				    luciferView.setImgLuciferScratchLeft();
	    		        }
	    		        else {
	    		        	luciferView.setImgLuciferScratchRight();
	    		        }
	    				break;
    		}
    	} else if(isRangedAttackPressed && luciferModel.getRangedAttackChargeCounter() >= LuciferModel.getRangedAttackChargeTime()) {	
    		FireBallModel newFireBallModel = new FireBallModel();
    		switch(luciferModel.getLastDirection()) {//Change the current image only if lucifer was moving to the Right or was waiting
	    		case -1:luciferView.setImgLuciferFireballLeft();
	    				newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 0, this.luciferModel.getType(), -LuciferModel.getRangedAttackSpeed(), 0, LuciferModel.getRangedAttackDamage());
	    				break;
	    		case 1: luciferView.setImgLuciferFireballRight();
	    				newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 180, this.luciferModel.getType(), LuciferModel.getRangedAttackSpeed(), 0, LuciferModel.getRangedAttackDamage());
	    				break;
	    		case 0: if(!this.luciferView.luciferDirection()) {
	    				    luciferView.setImgLuciferFireballLeft();
	    				    newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 0, this.luciferModel.getType(), -LuciferModel.getRangedAttackSpeed(), 0, LuciferModel.getRangedAttackDamage());
	    		        }
	    		        else {
	    		        	luciferView.setImgLuciferFireballRight();
	    		        	newFireBallModel = new FireBallModel(luciferView.getImageView().getLayoutX() + luciferView.getImageView().getImage().getWidth() / 2.0 - FireBallView.getImgFireBall().getWidth() / 2.0, luciferView.getImageView().getLayoutY(), 180, this.luciferModel.getType(), LuciferModel.getRangedAttackSpeed(), 0, LuciferModel.getRangedAttackDamage());
	    		        }
	    				break;
	    			}
    		    FireBallView newFireBallView = new FireBallView(luciferView.getLayer(), newFireBallModel);
			    this.addNewObjectInScene(new FireBallController(newFireBallModel, newFireBallView));
			 	luciferModel.setRangedAttackChargeCounter(0);
			 	luciferModel.setAnimationCounter(0);
    			luciferView.getLuciferStaminaView().getStatusBar().setWidth(0);
    		}
		}
	}

}
