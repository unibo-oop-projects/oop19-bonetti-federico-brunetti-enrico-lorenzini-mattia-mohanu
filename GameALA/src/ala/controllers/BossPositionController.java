package ala.controllers;

/**
 * All the boss have to implements this interface; it is important to remember that they update their hitbox with this method
 *
 */
public interface BossPositionController {
	
	/**
	 * check the position of the boss every sixtieth of second. 
	 */
	public void checkPosition();
}
