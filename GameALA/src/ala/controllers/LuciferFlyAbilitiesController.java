package ala.controllers;

import java.util.List;

public interface LuciferFlyAbilitiesController {

	/**
	 * move flying Lucifer character basing on keyboard pression
	 * 
	 */
	public void moveLucifer(boolean isLeftPressed, boolean isRightPressed);
	
	/**
	 *  make flying Lucifer character attack basing on keyboard pression
	 * 
	 */
	public void luciferAttack(List<DynamicGameObjectController> objectsInScene, boolean isMeleeAttackPressed, boolean isRangedAttackPressed, boolean isFinalAttackPressed);

}
