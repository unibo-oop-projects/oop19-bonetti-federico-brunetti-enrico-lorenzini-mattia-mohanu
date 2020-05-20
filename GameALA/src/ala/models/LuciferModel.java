package ala.models;

public class LuciferModel extends LuciferBasicModel {
	//Attributes:
	private static final double MAX_JUMP_HEIGHT = 400;
	private double currentJumpHeight = 0;
	private static final double DELTA_JUMP_MAX_VELOCITY = 50; //Lucifer sprite move up of this value every frame.
	private static final double DELTA_JUMP_MED_VELOCITY = 20;
	private static final double LUCIFER_SPEED = 4;

	//Constructor:
	LuciferModel(double x, double y, double r) {
		super(x, y, r, LUCIFER_SPEED);
	}

	//Getters&Setters:
	public static double getMaxJumpHeight() {
		return MAX_JUMP_HEIGHT;
	}

	public double getCurrentJumpHeight() {
		return currentJumpHeight;
	}

	public static double getDeltaJumpMaxVelocity() {
		return DELTA_JUMP_MAX_VELOCITY;
	}

	public static double getDeltaJumpMedVelocity() {
		return DELTA_JUMP_MED_VELOCITY;
	}

	public void setCurrentJumpHeight(double currentJumpHeight) {
		this.currentJumpHeight = currentJumpHeight;
	}

	//Methods:
	public void jumpManager() {
		if(this.getDy() < 0) {
			if(currentJumpHeight < 100) {
				currentJumpHeight += DELTA_JUMP_MAX_VELOCITY;
			}else if(currentJumpHeight < 300 && currentJumpHeight >= 100) {
				currentJumpHeight += DELTA_JUMP_MED_VELOCITY;
				this.setDy(-DELTA_JUMP_MED_VELOCITY);
			}else if(currentJumpHeight < MAX_JUMP_HEIGHT && currentJumpHeight >= 300) {
				currentJumpHeight += LuciferBasicModel.getDeltaJumpMinVelocity();
				this.setDy(-LuciferBasicModel.getDeltaJumpMinVelocity());
			}else if(currentJumpHeight == MAX_JUMP_HEIGHT) {
					this.setDy(LuciferBasicModel.getDeltaJumpMinVelocity());
					currentJumpHeight -= LuciferBasicModel.getDeltaJumpMinVelocity();//Because the first cycle go down
				}
			
		}
		else if(this.getDy() > 0) {
			
			if(currentJumpHeight <= MAX_JUMP_HEIGHT && currentJumpHeight > 300) {
				currentJumpHeight -= LuciferBasicModel.getDeltaJumpMinVelocity();
			}else if(currentJumpHeight <= 300 && currentJumpHeight > 100) {
				currentJumpHeight -= DELTA_JUMP_MED_VELOCITY;
				this.setDy(DELTA_JUMP_MED_VELOCITY);
			}else if(currentJumpHeight > 0 && currentJumpHeight <= 100) {
				currentJumpHeight -= DELTA_JUMP_MAX_VELOCITY;
				this.setDy(DELTA_JUMP_MAX_VELOCITY);
			}else if(currentJumpHeight == 0) {//MAX_JUMP_HEIGHT should be a multiple of DELTA_JUMP is very important for this.
				this.setDy(0);
			}
			
			
		}
	}
	

	public boolean checkBounds(boolean isLeftPressed, boolean isRightPressed) {
		double newX = this.getX();
    	// horizontal
    	if(Double.compare(newX, LuciferBasicModel.getLuciferMinX()) <= 0 && isLeftPressed) {
    	  this.setX(LuciferBasicModel.getLuciferMinX());
    	  this.setDx(0);
    	  return true;
    	} else if(Double.compare(newX, LuciferBasicModel.getLuciferMaxX()) >= 0 && isRightPressed) {
    	  this.setX(LuciferBasicModel.getLuciferMaxX());
    	  this.setDx(0);
    	  return true;
    	}
    	else {
    		return false;
    	}
	}
	
    
}
