package ala.models;

public class PurgatoryWalkingMiniBossModel extends PurgatoryWalkingEnemyModel {

	//There are 3 different classes for the enemies becausse in this way we can give them particular settings or future new features separately.
	
	private static final int TYPE = 5;
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 2;
	private static final double DY = 0;
	private static final double DR = 0;

	public PurgatoryWalkingMiniBossModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
