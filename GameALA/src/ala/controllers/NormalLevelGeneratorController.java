package ala.controllers;

public interface NormalLevelGeneratorController {

	/**
	 * Create game loop
	 * 
	 */
	public  void createGameLoop();
	/**
	 * Method used in the CreateGameLoop method that moves objects in scene
	 * 
	 */
	public void moveObjectsInScene();
	
	/**
	 * Method used in the CreateGameLoop method that make hell enemies attack
	 * 
	 */
	public void enemiesAttack();
}
