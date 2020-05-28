package ala.models;

public class PurgatoryWalkingEnemyModel extends StandardEnemyModel {

	private static final int TYPE = 3;
	private static final double HEALTH = 10;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;

	public PurgatoryWalkingEnemyModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
	
	public PurgatoryWalkingEnemyModel(double x, double y, double r, double dx, double dy, double dr, int type, double health, double damageOnContact) {
		super(x, y, R, dx, dy, dr, type, health, damageOnContact);
	}
}
