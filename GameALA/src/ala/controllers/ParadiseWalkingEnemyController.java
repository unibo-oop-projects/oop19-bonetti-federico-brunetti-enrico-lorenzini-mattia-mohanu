package ala.controllers;

import java.util.List;

import ala.models.ParadiseWalkingEnemyModel;
import ala.models.ParadiseWalkingMiniBossModel;
import ala.views.ParadiseWalkingEnemyView;
import ala.views.ParadiseWalkingMiniBossView;

public class ParadiseWalkingEnemyController extends StandardEnemyController {
	
	private ParadiseWalkingEnemyView paradiseWalkingEnemyView;
	
	private boolean attack;
	private int counter;
		
	public ParadiseWalkingEnemyController(ParadiseWalkingEnemyModel walkingEnemyModel, ParadiseWalkingEnemyView paradiseWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(walkingEnemyModel, paradiseWalkingEnemyView, dynamicObjectsInScene);
		this.paradiseWalkingEnemyView = paradiseWalkingEnemyView;
		this.paradiseWalkingEnemyView.archangelWalk();
		this.attack = false;
		this.counter = 0;
	}
	
	public ParadiseWalkingEnemyController(ParadiseWalkingMiniBossModel paradiseWalkingMiniBossModel, ParadiseWalkingMiniBossView paradiseWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(paradiseWalkingMiniBossModel, paradiseWalkingMiniBossView, dynamicObjectsInScene);
	}
	
	public void walkingEnemyAttack() {
		if(this.attack) {
			if(this.counter == 0) {
				this.paradiseWalkingEnemyView.archangelAttack();
			}
			this.counter++;
			if(this.counter == 60) {
				this.attack = false;
				this.counter = 0;
				this.paradiseWalkingEnemyView.archangelWalk();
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
