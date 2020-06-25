package ala.models;

/**
 * CerberoBodyModel class
 * 
 */
public class CerberoBodyModel extends DynamicGameObjectModel {
	//Attributes:
	private static final int TYPE = 8;
	private static final double START_ROTATION = 0;
	private static final double HEIGHT = 512;
	private static final double WIDTH = 512;
	private static final double D = 0;
	private static final double DAMAGE = 0;
	
	//Constructor:
	/**
	 * Constructor
	 * 
	 * @param x
	 * @param y
	 * 
	 */
	CerberoBodyModel(double x, double y) {
		super(x, y, START_ROTATION, TYPE, HEIGHT, WIDTH, D, D, D, DAMAGE);
	}
}
