package ala.models;

public class WalkingEnemyModel extends StandardEnemyModel {
	
	private static final String TYPE = "Walking Angel";
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 1;

	public WalkingEnemyModel(double x, double y, double r) {
		super(x, y, r, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
