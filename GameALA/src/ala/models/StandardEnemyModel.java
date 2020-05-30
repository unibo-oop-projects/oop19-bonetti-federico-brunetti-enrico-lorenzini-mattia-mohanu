package ala.models;

public class StandardEnemyModel extends GameObjectAliveModel{
	
	private static final double WIDTH = 64;
	private static final double HEIGHT = 128;
	private static final double MAX_DISTANCE = 100;
	private static final int STANDARD_DEATH_ANIMATION_COUNTER_VALUE = 0;
	private int deathAnimationCounter;
	
	private int currentPosition;
	
	public StandardEnemyModel(double x, double y, double r, double dx, double dy, double dr, int type, double health, double damageOnContact) {
		super(x, y, r, type, WIDTH, HEIGHT, dx, dy, dr, health, damageOnContact);
		this.deathAnimationCounter = STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
		this.currentPosition = 0;
	}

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

}

