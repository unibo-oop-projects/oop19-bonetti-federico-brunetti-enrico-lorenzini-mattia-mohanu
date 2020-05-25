package ala.models;

public class ParadiseShootingMiniBossModel extends ParadiseShootingEnemyModel {

	private static final String TYPE = "Shooting Paradise Mini Boss";
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;

	public ParadiseShootingMiniBossModel(double x, double y, double r) {
		super(x, y, r, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
