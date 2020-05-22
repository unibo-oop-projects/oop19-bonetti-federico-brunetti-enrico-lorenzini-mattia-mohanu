package ala.models;

public class MoonModel extends DynamicGameObjectModel {
	private static final String MOON_TYPE = "Moon";
	private static final double MOON_HEIGHT = 100;
	private static final double MOON_WIDTH = 1280;
	private static final double MOON_D = 0;
	private static final double MOON_ROTATION = 0;
	private static final double MOON_DAMAGE_ON_CONTACT = 0;
	
	public MoonModel(double x, double y) {
		super(x, y, MOON_ROTATION, MOON_TYPE, MOON_WIDTH, MOON_HEIGHT, MOON_D, MOON_D, MOON_D, MOON_DAMAGE_ON_CONTACT);
	}
}
