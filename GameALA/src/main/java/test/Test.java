package test;

import static org.junit.jupiter.api.Assertions.*;

import ala.models.CurrentLevelModel;
import ala.models.HitBox;
import ala.models.LuciferModel;
import ala.models.ParadiseWalkingEnemyModel;
import ala.models.PlatformModel;
import ala.models.StandardEnemyModel;

class Test {

    private CurrentLevelModel level;
    private LuciferModel lucifer;
    private StandardEnemyModel enemy;
    private PlatformModel platform;

    @org.junit.Before
    public void init() {
        this.lucifer = new LuciferModel(0, 0);
        this.enemy = new ParadiseWalkingEnemyModel(0, 0);
        this.platform = new PlatformModel(0, 0);
    }

    @org.junit.Test
    public void testLucifer() {
        //Test if Lucifer correctly die
        assertNotEquals(0, this.lucifer.getHealth());
        assertTrue(this.lucifer.isAlive());
        assertTrue(this.lucifer.getHealth()==100);
        lucifer.setHealth(-10);
        assertFalse(this.lucifer.isAlive());
        lucifer.setHealth(0);
        assertFalse(this.lucifer.isAlive());
        //Test if Lucifer can actually stay on a platform
        assertFalse(this.lucifer.isLuciferOnPlatform());
        lucifer.setLuciferOnPlatform(true);
        assertTrue(this.lucifer.isLuciferOnPlatform());
        
    }
    
    @org.junit.Test
    public void testStandardEnemyModel() {
        //Test enemy health
        assertNotEquals(0,this.enemy.getHealth());
        assertTrue(this.enemy.isAlive());
        assertTrue(20==this.enemy.getHealth());
        this.enemy.setHealth(30);
        assertNotEquals(20,this.enemy.getHealth());
        assertTrue(this.enemy.getHealth()==30);
        //Test if enemy can attack Lucifer
        assertFalse(this.enemy.isRanged());
        this.enemy.checkRanged(this.lucifer.getY());
        assertTrue(this.enemy.isRanged());
        this.lucifer.setY(800);
        this.enemy.checkRanged(this.lucifer.getY());
        assertFalse(this.enemy.isRanged());
        //Test enemy movement (in paradise)
        assertEquals(0, this.enemy.getCurrentPosition());
        this.enemy.setCurrentPosition(10);
        assertEquals(10, this.enemy.getCurrentPosition());
        //Test enemy damage on contact
        assertTrue(this.enemy.getDamageOnContact()==1);
    }
    
    @org.junit.Test
    public void testCollision() {
        //Test collisions between Lucifer, platform and enemy
        assertTrue(this.lucifer.getHitBox().checkCollision(this.platform.getHitBox()));
        assertTrue(this.lucifer.getHitBox().checkCollision(this.enemy.getHitBox()));
        this.lucifer.setHitBox(new HitBox(200,300,200,100));
        assertFalse(this.lucifer.getHitBox().checkCollision(this.enemy.getHitBox()));
        this.lucifer.setHitBox(new HitBox(0,0,0,0));
        assertTrue(this.lucifer.getHitBox().checkCollision(this.enemy.getHitBox()));
    }
}
