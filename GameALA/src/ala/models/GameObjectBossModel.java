package ala.models;

/**
 * GameObjectBossModel class
 * 
 */
public abstract class GameObjectBossModel extends GameObjectAliveModel{

	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * @param r
	 * @param type
	 * @param width
	 * @param dx
	 * @param dy
	 * @param dr
	 * @param maxHealth
	 * @param damageOnContact
	 * 
	 */
	GameObjectBossModel(double x, double y, double r, int type, double height, double width, double dx, double dy, double dr,
			double maxHealth, double damage) {
		super(x, y, r, type, height, width, dx, dy, dr, maxHealth, damage);
	}

	public abstract void checkPosition();
}
