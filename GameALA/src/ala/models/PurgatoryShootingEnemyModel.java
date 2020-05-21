package ala.models;

public class PurgatoryShootingEnemyModel extends StandardEnemyModel {

	private static final String TYPE = "Shooting Purgatory Enemy";
	private static final double HEALTH = 10;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double DX = 0;
	private static final double DY = 0;
	private static final double DR = 0;

	public PurgatoryShootingEnemyModel(double x, double y, double r) {
		super(x, y, r, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
	
	public PurgatoryShootingEnemyModel(double x, double y, double r, double dx, double dy, double dr, String type, double health, double damageOnContact) {
		super(x, y, r, dx, dy, dr, type, health, damageOnContact);
	}
}
