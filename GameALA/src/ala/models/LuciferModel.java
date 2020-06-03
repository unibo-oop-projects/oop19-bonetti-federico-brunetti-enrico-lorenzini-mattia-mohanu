package ala.models;

public class LuciferModel extends LuciferBasicModel {
	//Attributes:
	private static final double MAX_JUMP_HEIGHT = 400;
	private double currentJumpHeight = 0;
	private double currentJumpDelay = LUCIFER_JUMP_DELAY;
	private static final double DELTA_JUMP_MAX_VELOCITY = 50; //Lucifer sprite move up of this value every frame.
	private static final double DELTA_JUMP_MED_VELOCITY = 20;
	private static final double DELTA_JUMP_MIN_VELOCITY = 10;
	private static final double LUCIFER_X_SPEED = 5;
	private static final double LUCIFER_JUMP_DELAY = 60;
	private boolean luciferOnPlatform = false;

	//Constructor:
	public LuciferModel(double x, double y) {
		super(x, y);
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

	public boolean isLuciferOnPlatform() {
		return luciferOnPlatform;
	}

	public void setLuciferOnPlatform(boolean luciferOnPlatform) {
		this.luciferOnPlatform = luciferOnPlatform;
	}

	public static double getLuciferXSpeed() {
		return LUCIFER_X_SPEED;
	}
	
	public static double getLuciferJumpDelay() {
		return LUCIFER_JUMP_DELAY;
	}

	public void setCurrentJumpDelay(double currentJumpDelay) {
		this.currentJumpDelay = currentJumpDelay;
	}

	public double getCurrentJumpDelay() {
		return currentJumpDelay;
	}

	//Methods:
	public void jumpManager() {
		if(this.getDy() == 0 && !this.luciferOnPlatform) {
			this.setDy(5);
		}
		else if(this.getDy() < 0) {
			if(currentJumpHeight < 100) {
				currentJumpHeight += DELTA_JUMP_MAX_VELOCITY;
			}else if(currentJumpHeight < 300 && currentJumpHeight >= 100) {
				currentJumpHeight += DELTA_JUMP_MED_VELOCITY;
				this.setDy(-DELTA_JUMP_MED_VELOCITY);
			}else if(currentJumpHeight < MAX_JUMP_HEIGHT && currentJumpHeight >= 300) {
				currentJumpHeight += DELTA_JUMP_MIN_VELOCITY;
				this.setDy(-DELTA_JUMP_MIN_VELOCITY);
			}else if(currentJumpHeight == MAX_JUMP_HEIGHT) {
					this.setDy(DELTA_JUMP_MIN_VELOCITY);
					currentJumpHeight -= DELTA_JUMP_MIN_VELOCITY;//Because the first cycle go down
				}
			
		}
		else if(this.getDy() > 0) {
			
			if(currentJumpHeight <= MAX_JUMP_HEIGHT && currentJumpHeight > 300) {
				currentJumpHeight -= DELTA_JUMP_MIN_VELOCITY;
			}else if(currentJumpHeight <= 300 && currentJumpHeight > 100) {
				currentJumpHeight -= DELTA_JUMP_MED_VELOCITY;
				this.setDy(DELTA_JUMP_MED_VELOCITY);
			}else if(currentJumpHeight > 0 && currentJumpHeight <= 100) {
				currentJumpHeight -= DELTA_JUMP_MAX_VELOCITY;
				this.setDy(DELTA_JUMP_MAX_VELOCITY);
			}else if(!this.luciferOnPlatform) {//MAX_JUMP_HEIGHT should be a multiple of DELTA_JUMP is very important for this.
				this.currentJumpHeight = MAX_JUMP_HEIGHT;
			}
			
			
		}
	}
	

	
	
    
}
