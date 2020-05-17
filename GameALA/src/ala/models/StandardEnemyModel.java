package ala.models;

public class StandardEnemyModel extends GameObjectAliveModel{
	
	private static final double WIDTH = 64;
	private static final double HEIGHT = 128;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;
	private static final double MAX_DISTANCE = 100;
	
	private int currentPosition;
	private boolean firing;
	
	public StandardEnemyModel(double x, double y, double r, String type, double health, double damageOnContact) {
		super(x, y, r, type, WIDTH, HEIGHT, DX, DY, DR, health, damageOnContact);
		this.currentPosition = 0;
		this.firing = false;
	}
	public void moveEnemy() {
		if(!firing) {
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

}

