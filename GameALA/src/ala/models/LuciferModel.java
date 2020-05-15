package ala.models;

public class LuciferModel extends GameObjectAliveModel{
	//Attributes:(To organize better)
	private static final double LUCIFER_MAX_HEALTH = 100;
	private static final double LUCIFER_DAMAGE_ON_CONTACT = 0;
	private static final double START_D = 0;
	private static final double LUCIFER_WIDTH = 86;
	private static final double LUCIFER_HEIGHT = 172;
	
	private static final double DELTA_JUMP_MIN_VELOCITY = 5;
    private static final double LUCIFER_SPEED = 4;
    private int lastDirection = 0;
	private static final double LUCIFER_MAX_X = 1280 - LUCIFER_WIDTH;
	private static final double LUCIFER_MIN_X = 0;
	//Ranges Attack damage:
	private static final double RANGED_ATTACK_DAMAGE = 10;
	//Ranged Attack speed:
	private static final double RANGED_ATTACK_SPEED = 12.0;
	//Ranged Attack charge Variables
	private static final double RANGED_ATTACK_CHARGE_TIME = 60; // the cannon can fire every n frames 
	private static final double FINAL_ATTACK_CHARGE_TIME = 600; // 10 seconds
	private double rangedAttackChargeCounter = RANGED_ATTACK_CHARGE_TIME; // initially the cannon is charged
	private double finalAttackChargeCounter = FINAL_ATTACK_CHARGE_TIME; // initially the cannon is charged
	private static final double ANIMATION_TIME = 60;
	private double animationCounter = ANIMATION_TIME;
	//Ranged Attack Bonus Variables(Possible Final Attack)
	private static final double RANGED_ATTACKS = 9; // number of bullets which the cannon can fire in 1 shot (center, left, right)
	private static final double RANGED_ATTACKS_SPREAD = 0.6; // dx of left and right bullets
	private static final double MAX_JUMP_HEIGHT = 400;
	private double currentJumpHeight = 0;
	private static final double DELTA_JUMP_MAX_VELOCITY = 50; //Lucifer sprite move up of this value every frame.
	private static final double DELTA_JUMP_MED_VELOCITY = 20;

	//Constructor:
	LuciferModel(double x, double y, double r) {
		super(x, y, r, "lucifer", LUCIFER_WIDTH, LUCIFER_HEIGHT, START_D, START_D, START_D, LUCIFER_MAX_HEALTH, LUCIFER_DAMAGE_ON_CONTACT);
	}

	//Getters&Setters:
	public static double getLuciferSpeed() {
		return LUCIFER_SPEED;
	}
	
	public static double getLuciferMaxX() {
		return LUCIFER_MAX_X;
	}

	public static double getLuciferMinX() {
		return LUCIFER_MIN_X;
	}

	public static double getRangedAttackSpeed() {
		return RANGED_ATTACK_SPEED;
	}

	public static double getRangedAttackChargeTime() {
		return RANGED_ATTACK_CHARGE_TIME;
	}

	public static double getRangedAttacks() {
		return RANGED_ATTACKS;
	}

	public static double getDeltaJumpMinVelocity() {
		return DELTA_JUMP_MIN_VELOCITY;
	}

	public static double getDeltaJumpMaxVelocity() {
		return DELTA_JUMP_MAX_VELOCITY;
	}

	public static double getDeltaJumpMedVelocity() {
		return DELTA_JUMP_MED_VELOCITY;
	}
	
	public double getCurrentJumpHeight() {
		return currentJumpHeight;
	}

	public void setCurrentJumpHeight(double currentJumpHeight) {
		this.currentJumpHeight = currentJumpHeight;
	}

	public int getLastDirection() {
		return lastDirection;
	}

	public void setLastDirection(int lastDirection) {
		this.lastDirection = lastDirection;
	}	

	public double getRangedAttackChargeCounter() {
		return rangedAttackChargeCounter;
	}

	public void setRangedAttackChargeCounter(double rangedAttackChargeCounter) {
		this.rangedAttackChargeCounter = rangedAttackChargeCounter;
	}

	public double getFinalAttackChargeCounter() {
		return finalAttackChargeCounter;
	}

	public void setFinalAttackChargeCounter(double finalAttackChargeCounter) {
		this.finalAttackChargeCounter = finalAttackChargeCounter;
	}

	public double getAnimationCounter() {
		return animationCounter;
	}

	public void setAnimationCounter(double animationCounter) {
		this.animationCounter = animationCounter;
	}

	public static double getFinalAttackChargeTime() {
		return FINAL_ATTACK_CHARGE_TIME;
	}

	public static double getAnimationTime() {
		return ANIMATION_TIME;
	}

	public static double getRangedAttacksSpread() {
		return RANGED_ATTACKS_SPREAD;
	}

	public static double getMaxJumpHeight() {
		return MAX_JUMP_HEIGHT;
	}

	public static double getRangedAttackDamage() {
		return RANGED_ATTACK_DAMAGE;
	}
	
	public static double getLuciferWidth() {
		return LUCIFER_WIDTH;
	}

	public static double getLuciferHeight() {
		return LUCIFER_HEIGHT;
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
			}else if(currentJumpHeight == 0) {//MAX_JUMP_HEIGHT should be a multiple of DELTA_JUMP is very important for this.
				this.setDy(0);
			}
			
			
		}
	}
	
	public boolean checkBounds(boolean isLeftPressed, boolean isRightPressed) {
		double newX = this.getX();
    	// horizontal
    	if(Double.compare(newX, LUCIFER_MIN_X) <= 0 && isLeftPressed) {
    	  this.setX(LUCIFER_MIN_X);
    	  this.setDx(0);
    	  return true;
    	} else if(Double.compare(newX, LUCIFER_MAX_X) >= 0 && isRightPressed) {
    	  this.setX(LUCIFER_MAX_X);
    	  this.setDx(0);
    	  return true;
    	}
    	else {
    		return false;
    	}
	}
	
    
}
