package ala.models;

/**
 * HellShootingMiniBossModel class
 * 
 */
public class HellShootingMiniBossModel extends HellShootingEnemyModel {

	//Attributes:
	private static final int TYPE = 6;
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 0;
	private static final double DY = 0;
	private static final double DR = 0;

	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * 
	 */
	public HellShootingMiniBossModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
