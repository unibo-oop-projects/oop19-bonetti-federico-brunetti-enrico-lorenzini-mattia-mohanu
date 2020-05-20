package ala.models;

public class StandardEnemyModel extends GameObjectAliveModel{
	
	private static final double WIDTH = 64;
	private static final double HEIGHT = 128;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;
	private static final double MAX_DISTANCE = 100;
	private static final int STANDARD_DEATH_ANIMATION_COUNTER_VALUE = 0;
	private int deathAnimationCounter;
	
	private int currentPosition;
	private boolean firing;
	private boolean hitting;
	
	public StandardEnemyModel(double x, double y, double r, String type, double health, double damageOnContact) {
		super(x, y, r, type, WIDTH, HEIGHT, DX, DY, DR, health, damageOnContact);
		
		this.deathAnimationCounter = STANDARD_DEATH_ANIMATION_COUNTER_VALUE;
		
		this.currentPosition = 0;
		this.firing = false;
		this.hitting = false;
	}
	public void moveEnemy() {
		if(!this.firing && !this.hitting) {
			if(this.getDx() < 0) {
				this.currentPosition--;
				if(this.currentPosition < -MAX_DISTANCE) {
					this.setDx(DX);
				}
			} 
			else if(this.getDx() > 0) {
				this.currentPosition++;
				if(this.currentPosition > MAX_DISTANCE) {
					this.setDx(-DX);
				}
			}
		}
		
	}

	public int getCurrentPosition() {
		return currentPosition;
	}

	public boolean isFiring() {
		return firing;
	}

	public void setFiring(boolean firing) {
		this.firing = firing;
	}
	
	public boolean isHitting() {
		return hitting;
	}
	
	public void setHitting(boolean hitting) {
		this.hitting = hitting;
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
	

}

