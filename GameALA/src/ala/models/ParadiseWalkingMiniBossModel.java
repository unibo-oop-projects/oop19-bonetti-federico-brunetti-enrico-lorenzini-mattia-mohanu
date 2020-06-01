package ala.models;

public class ParadiseWalkingMiniBossModel extends ParadiseWalkingEnemyModel {

	private static final int TYPE = 5;
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 2;
	private static final double R = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;

	public ParadiseWalkingMiniBossModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
