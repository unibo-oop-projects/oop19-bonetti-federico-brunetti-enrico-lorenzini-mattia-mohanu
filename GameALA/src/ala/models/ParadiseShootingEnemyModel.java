package ala.models;

/**
 * ParadiseShootingEnemyModel class
 * 
 */
public class ParadiseShootingEnemyModel extends StandardEnemyModel implements ParadiseEnemiesAbilitiesModel {
	
	//Attributes:
	private static final int TYPE = 4;
	private static final double HEALTH = 10;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;
	private static final double WIDTH = 64;
	private static final double HEIGHT = 128;
	
	private boolean firing;

	//Constructors:
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * 
	  */
	public ParadiseShootingEnemyModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT, WIDTH, HEIGHT);
		this.firing = false;
	}
	
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * @param dx
	  * @param dy
	  * @param dr
	  * @param type
	  * @param health
	  * @param damageOnContact
	  * 
	  */
	public ParadiseShootingEnemyModel(double x, double y, double r, double dx, double dy, double dr, int type, double health, double damageOnContact) {
		super(x, y, R, dx, dy, dr, type, health, damageOnContact, WIDTH, HEIGHT);
		this.firing = false;
	}
	
	//Getters and setters:
	public boolean isFiring() {
		return firing;
	}

	public void setFiring(boolean firing) {
		this.firing = firing;
	}

	/**
	  * make paradise shooting enemies move right and left up to a maximum distance
	  * 
	  */
	@Override
	public void moveEnemy() {
		if(this.isAlive() && !this.firing) {
			if(this.getDx() < 0) {
				this.setCurrentPosition(this.getCurrentPosition() - 1);
				if(this.getCurrentPosition() < -StandardEnemyModel.getMaxDistance()) {
					this.setDx(DX);
				}
			}
			else if(this.getDx() > 0) {
				this.setCurrentPosition(this.getCurrentPosition() + 1);
				if(this.getCurrentPosition() > StandardEnemyModel.getMaxDistance()) {
					this.setDx(-DX);
				}
			}
		}
	}
}
