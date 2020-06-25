package test_JUnit;

import static org.junit.Assert.*;

import ala.models.CurrentLevelModel;
import ala.models.HitBox;
import ala.models.LuciferModel;

public class Test {

	CurrentLevelModel level;
	
	@org.junit.Before
	public void init() {
		level = new CurrentLevelModel();
	}
	
	//test collisione elementi attacchi a distanza per fare in modo che non si colpiscano a vicenda
	
	//test collisione uscita da schermo
	
	//test movimento hibox
	
	@org.junit.Test
	public void testLuciferHealth() {
		LuciferModel lucifer = new LuciferModel(0, 0);
		assertNotEquals(0,lucifer.getHealth());
		assertTrue(lucifer.isAlive());
		lucifer.setHealth(-10);
		assertFalse(lucifer.isAlive());
		lucifer.setHealth(10);
		assertTrue(lucifer.isAlive());
		lucifer.setHealth(0);
		assertFalse(lucifer.isAlive());
	}
	
	@org.junit.Test
	public void testCollision() {
		HitBox hitBox = new HitBox(10,10,10,10);
		HitBox hitBox1 = new HitBox(10,10,10,10);
		assertTrue(hitBox.checkCollision(hitBox1));
	}
	
	@org.junit.Test
	public void testCurrentLevel() {
	assertEquals(0,CurrentLevelModel.getCurrentLevel());
	CurrentLevelModel.setCurrentLevel(5);
	assertNotEquals(0,CurrentLevelModel.getCurrentLevel());
	assertEquals(5,CurrentLevelModel.getCurrentLevel());
	CurrentLevelModel.forceSetCurrentLevel0();
	assertEquals(0,CurrentLevelModel.getCurrentLevel());
	}
}
