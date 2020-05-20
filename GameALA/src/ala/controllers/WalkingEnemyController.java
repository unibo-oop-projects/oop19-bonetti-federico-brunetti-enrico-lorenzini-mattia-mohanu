package ala.controllers;

import java.util.List;

import ala.models.WalkingEnemyModel;
import ala.views.StandardEnemyView;

public class WalkingEnemyController extends StandardEnemyController {
	
	private StandardEnemyView standardEnemyView;
	
	private boolean attack;
	private int counter;
		
	public WalkingEnemyController(WalkingEnemyModel walkingEnemyModel, StandardEnemyView standardEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(walkingEnemyModel, standardEnemyView, dynamicObjectsInScene);
		this.standardEnemyView = standardEnemyView;
		this.standardEnemyView.archangelWalk();
		this.attack = false;
		this.counter = 0;
	}
	
	public void walkingEnemyAttack() {
		if(this.attack) {
			if(this.counter == 0) {
				this.standardEnemyView.archangelAttack();
			}
			this.counter++;
			if(this.counter == 60) {
				this.attack = false;
				this.counter = 0;
				this.standardEnemyView.archangelAttack();
			}
		}
	}

	public boolean isAttack() {
		return attack;
	}

	public int getCounter() {
		return counter;
	}

	public void setAttack(boolean attack) {
		this.attack = attack;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}
	
}
