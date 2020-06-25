package ala.models;

/**
 * ScratchModel class
 * 
 */
public class ScratchModel extends DynamicGameObjectModel {
	//Attributes:
	private static final double SCRATCH_WIDTH = 58;
	private static final double SCRATCH_HEIGHT = 166;
	private static final double SCRATCH_DELTA_ROTATION = 0;
	private static final double SCRATCH_DELTA_X = 0;
	private static final double SCRATCH_DELTA_Y = 0;
	private static final double DAMAGE_ON_CONTACT = 20;
	
	//Constructor:
	public ScratchModel() { }
	
	/**
	  * Constructor
	  * 
	  * @param x
	  * @param y
	  * @param r
	  * @param type
	  * 
	  */
	public ScratchModel(double x, double y, double r, int type) {
    	super( x, y, r, type, SCRATCH_WIDTH, SCRATCH_HEIGHT, SCRATCH_DELTA_X, SCRATCH_DELTA_Y, SCRATCH_DELTA_ROTATION, DAMAGE_ON_CONTACT );
    }
	
}
