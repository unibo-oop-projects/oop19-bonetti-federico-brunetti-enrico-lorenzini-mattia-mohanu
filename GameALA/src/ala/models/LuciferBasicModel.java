package ala.models;

import java.util.List;

public class LuciferBasicModel extends GameObjectAliveModel {

	//Attributes:(To organize better)
	private static final double LUCIFER_MAX_HEALTH = 100;
	private static final double LUCIFER_DAMAGE_ON_CONTACT = 0;
	private static final double START_D = 0;
	private static final double LUCIFER_WIDTH = 86;
	private static final double LUCIFER_HEIGHT = 172;
	
	private static final double DELTA_JUMP_MIN_VELOCITY = 5;
    private double luciferSpeed;
    private int lastDirection = 0;
    private static final double LUCIFER_R = 0;
    private static final int LUCIFER_TYPE = 7;
	private static final double LUCIFER_MAX_X = 1280 - LUCIFER_WIDTH;
	private static final double LUCIFER_MIN_X = 0;
	//Ranges Attack damage:
	private static final double RANGED_ATTACK_DAMAGE = 10;
	//Ranged Attack speed:
	private static final double RANGED_ATTACK_SPEED = 12.0;
	//Ranged Attack charge Variables
	private static final double RANGED_ATTACK_CHARGE_TIME = 60; // the cannon can fire every n frames
	private static final double MELEE_ATTACK_CHARGE_TIME = 60;

	private static final double MELEE_DESPAWN_TIME = 30;
	
	private static final double FINAL_ATTACK_CHARGE_TIME = 600; // 10 seconds
	private double rangedAttackChargeCounter = RANGED_ATTACK_CHARGE_TIME; // initially the cannon is charged
	private double meleeAttackChargeCounter = MELEE_ATTACK_CHARGE_TIME;
	private double finalAttackChargeCounter = FINAL_ATTACK_CHARGE_TIME; // initially the cannon is charged
	
	private double meleeDespawnTimer = MELEE_DESPAWN_TIME;
	
	private static final double ANIMATION_TIME = 60;
	private double animationCounter = ANIMATION_TIME;
	//Ranged Attack Bonus Variables(Possible Final Attack)
	private static final double RANGED_ATTACKS = 9; // number of bullets which the cannon can fire in 1 shot (center, left, right)
	private static final double RANGED_ATTACKS_SPREAD = 0.6; // dx of left and right bullets
	
	//Constructor:
	LuciferBasicModel(double x, double y, double luciferSpeed) {
		super(x, y, LUCIFER_R, LUCIFER_TYPE, LUCIFER_WIDTH, LUCIFER_HEIGHT, START_D, START_D, START_D, LUCIFER_MAX_HEALTH, LUCIFER_DAMAGE_ON_CONTACT);
		this.luciferSpeed = luciferSpeed;
	}

	public static double getLuciferMaxHealth() {
		return LUCIFER_MAX_HEALTH;
	}

	public static double getLuciferDamageOnContact() {
		return LUCIFER_DAMAGE_ON_CONTACT;
	}

	public static double getStartD() {
		return START_D;
	}

	public static double getLuciferWidth() {
		return LUCIFER_WIDTH;
	}

	public static double getLuciferHeight() {
		return LUCIFER_HEIGHT;
	}

	public static double getDeltaJumpMinVelocity() {
		return DELTA_JUMP_MIN_VELOCITY;
	}

	public double getLuciferSpeed() {
		return luciferSpeed;
	}

	public int getLastDirection() {
		return lastDirection;
	}

	public static double getLuciferMaxX() {
		return LUCIFER_MAX_X;
	}

	public static double getLuciferMinX() {
		return LUCIFER_MIN_X;
	}

	public static double getRangedAttackDamage() {
		return RANGED_ATTACK_DAMAGE;
	}

	public static double getRangedAttackSpeed() {
		return RANGED_ATTACK_SPEED;
	}

	public static double getRangedAttackChargeTime() {
		return RANGED_ATTACK_CHARGE_TIME;
	}

	public static double getFinalAttackChargeTime() {
		return FINAL_ATTACK_CHARGE_TIME;
	}

	public double getRangedAttackChargeCounter() {
		return rangedAttackChargeCounter;
	}

	public double getFinalAttackChargeCounter() {
		return finalAttackChargeCounter;
	}

	public static double getAnimationTime() {
		return ANIMATION_TIME;
	}

	public double getAnimationCounter() {
		return animationCounter;
	}

	public static double getRangedAttacks() {
		return RANGED_ATTACKS;
	}

	public static double getRangedAttacksSpread() {
		return RANGED_ATTACKS_SPREAD;
	}

	public void setLastDirection(int lastDirection) {
		this.lastDirection = lastDirection;
	}

	public void setRangedAttackChargeCounter(double rangedAttackChargeCounter) {
		this.rangedAttackChargeCounter = rangedAttackChargeCounter;
	}

	public void setFinalAttackChargeCounter(double finalAttackChargeCounter) {
		this.finalAttackChargeCounter = finalAttackChargeCounter;
	}

	public void setAnimationCounter(double animationCounter) {
		this.animationCounter = animationCounter;
	}
	
	public double getMeleeAttackChargeCounter() {
		return meleeAttackChargeCounter;
	}

	public void setMeleeAttackChargeCounter(double meleeAttackChargeCounter) {
		this.meleeAttackChargeCounter = meleeAttackChargeCounter;
	}
	
	public static double getMeleeAttackChargeTime() {
		return MELEE_ATTACK_CHARGE_TIME;
	}
	
	//Methods:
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

	public double getMeleeDespawnTimer() {
		return meleeDespawnTimer;
	}

	public void setMeleeDespawnTimer(double meleeDespawnTimer) {
		this.meleeDespawnTimer = meleeDespawnTimer;
	}

	public List<Integer> getScratchTimer() {
		return scratchTimer;
	}
}
