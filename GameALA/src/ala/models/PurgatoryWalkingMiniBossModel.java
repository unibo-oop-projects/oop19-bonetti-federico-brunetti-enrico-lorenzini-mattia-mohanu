package ala.models;

/**
 * PurgatoryWalkingMiniBossModel class
 * 
 */
public class PurgatoryWalkingMiniBossModel extends PurgatoryWalkingEnemyModel {

	//Attributes:
	private static final int TYPE = 5;
	private static final double HEALTH = 20;
	private static final double DAMAGE_ON_CONTACT = 2;
	private static final double R = 0;
	private static final double DX = 2;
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
	public PurgatoryWalkingMiniBossModel(double x, double y) { 
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT);
	}
}
