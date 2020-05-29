package ala.models;

public class PurgatoryShootingEnemyModel extends StandardEnemyModel {

	private static final int TYPE = 4;
	private static final double HEALTH = 10;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 0;
	private static final double DY = 0;
	private static final double DR = 0;

	public PurgatoryShootingEnemyModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
	
	public PurgatoryShootingEnemyModel(double x, double y, double r, double dx, double dy, double dr, int type, double health, double damageOnContact) {
		super(x, y, R, dx, dy, dr, type, health, damageOnContact);
	}
}
