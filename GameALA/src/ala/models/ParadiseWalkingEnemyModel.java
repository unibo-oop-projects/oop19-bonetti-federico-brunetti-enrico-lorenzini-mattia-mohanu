package ala.models;

public class ParadiseWalkingEnemyModel extends StandardEnemyModel {
	
	private static final String TYPE = "Walking Angel";
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 1;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;

	public ParadiseWalkingEnemyModel(double x, double y, double r) {
		super(x, y, r, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
	
	public ParadiseWalkingEnemyModel(double x, double y, double r, double dx, double dy, double dr, String type, double health, double damageOnContact) {
		super(x, y, r, dx, dy, dr, type, health, damageOnContact);
	}
}
