package ala.models;

/**
 * GameObjectBossModel class
 * 
 */
public abstract class GameObjectBossModel extends GameObjectAliveModel{

	GameObjectBossModel(double x, double y, double r, int type, double height, double width, double dx, double dy, double dr,
			double maxHealth, double damage) {
		super(x, y, r, type, height, width, dx, dy, dr, maxHealth, damage);
	}

	public abstract void checkPosition();
}
