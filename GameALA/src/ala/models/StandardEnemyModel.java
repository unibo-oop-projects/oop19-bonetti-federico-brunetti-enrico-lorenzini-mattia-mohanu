package ala.models;

/**
 * StandardEnemyModel class
 * 
 */
public abstract class StandardEnemyModel extends GameObjectAliveModel{
	
	//Attributes:
	private static final double MAX_DISTANCE = 100;
	private static final int STANDARD_DEATH_ANIMATION_COUNTER_VALUE = 0;
	
	private int deathAnimationCounter;
	private int currentPosition;
	private boolean ranged;
	
	//Constructors:
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * @param r
	  * @param dx
	  * @param dy
	  * @param dr
	  * @param type
	  * @param health
	  * @param damageOnContact
	  * @param width
	  * @param height
	  * 
	  */
	public StandardEnemyModel(double x, double y, double r, double dx, double dy, double dr, int type, double health, double damageOnContact, double width, double height) {
		super(x, y, r, type, width, height, dx, dy, dr, health, damageOnContact);
		this.deathAnimationCounter = STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
		this.currentPosition = 0;
		this.ranged = false;
	}

	//Getters and setters:
	public int getCurrentPosition() {
		return currentPosition;
	}
	
	public static int getStandardDeathAnimationCounterValue() {
		return STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
	}
	
	public int getDeathAnimationCounter() {
		return deathAnimationCounter;
	}
	
	public void setDeathAnimationCounter(int deathAnimationCounter) {
		this.deathAnimationCounter = deathAnimationCounter;
	}
	
	public void setCurrentPosition(int currentPosition) {
		this.currentPosition = currentPosition;
	}

	public static double getMaxDistance() {
		return MAX_DISTANCE;
	}

	public boolean isRanged() {
		return ranged;
	}

	public void setRanged(boolean ranged) {
		this.ranged = ranged;
	}

	/**
	  * check if Lucifer is in range of enemy attacks
	  * 
	  * @param luciferY
	  * 	   take trace of Lucifer y position
	  * 
	  */
	public void checkRanged(double luciferY) {
		if(Math.abs(luciferY) - Math.abs(this.getY()) < 650) {
			this.setRanged(true);
		} else {
			this.setRanged(false);
		}
		
	}

}

