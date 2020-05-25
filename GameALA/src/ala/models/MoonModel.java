package ala.models;

public class MoonModel extends DynamicGameObjectModel {
	private static final int MOON_TYPE = 8;//has the same type of the boss because refer Caino that is a boss.
	private static final double MOON_HEIGHT = 100;
	private static final double MOON_WIDTH = 1280;
	private static final double MOON_D = 0;
	private static final double MOON_ROTATION = 0;
	private static final double MOON_DAMAGE_ON_CONTACT = 0;
	
	public MoonModel(double x, double y) {
		super(x, y, MOON_ROTATION, MOON_TYPE, MOON_WIDTH, MOON_HEIGHT, MOON_D, MOON_D, MOON_D, MOON_DAMAGE_ON_CONTACT);
	}
}
