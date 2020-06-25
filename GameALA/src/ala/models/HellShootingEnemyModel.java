package ala.models;

/**
 * make DynamicGameObject move
 * 
 */
public class HellShootingEnemyModel extends StandardEnemyModel {

	//Attributes:
	private static final int TYPE = 4;
	private static final double HEALTH = 10;
	private static final double DAMAGE_ON_CONTACT = 0;
	private static final double R = 0;
	private static final double DX = 0;
	private static final double DY = 0;
	private static final double DR = 0;
	private static final double WIDTH = 128;
	private static final double HEIGHT = 256;

	//Constructors:
	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * 
	 */
	public HellShootingEnemyModel(double x, double y) {
		super(x, y, R, DX, DY, DR, TYPE, HEALTH, DAMAGE_ON_CONTACT, WIDTH, HEIGHT);
	}
	
	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * @param r
	 * @param dx
	 * @param dy
	 * @param dr
	 * @param type
	 * @param health
	 * @param damageOnContact
	 * 
	 */
	public HellShootingEnemyModel(double x, double y, double r, double dx, double dy, double dr, int type, double health, double damageOnContact) {
		super(x, y, r, dx, dy, dr, type, health, damageOnContact, WIDTH, HEIGHT);
	}
}
