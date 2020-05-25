package ala.controllers;

import java.util.List;

import ala.models.PurgatoryWalkingEnemyModel;
import ala.models.PurgatoryWalkingMiniBossModel;
import ala.views.PurgatoryWalkingEnemyView;
import ala.views.PurgatoryWalkingMiniBossView;

public class PurgatoryWalkingEnemyController extends StandardEnemyController {

	private PurgatoryWalkingEnemyView purgatoryWalkingEnemyView;
	
	private boolean attack;
	private int counter;
		
	public PurgatoryWalkingEnemyController(PurgatoryWalkingEnemyModel purgatoryWalkingEnemyModel, PurgatoryWalkingEnemyView purgatoryWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingEnemyModel, purgatoryWalkingEnemyView, dynamicObjectsInScene);
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
		this.purgatoryWalkingEnemyView.purgatoryEnemyWalking();
		this.attack = false;
		this.counter = 0;
	}
	
	public void walkingEnemyAttack() {
		if(this.attack) {
			if(this.counter == 0) {
				this.purgatoryWalkingEnemyView.purgatoryEnemyAttack();
			}
			this.counter++;
			if(this.counter == 60) {
				this.attack = false;
				this.counter = 0;
				this.purgatoryWalkingEnemyView.purgatoryEnemyWalking();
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
	
	public PurgatoryWalkingEnemyController(PurgatoryWalkingMiniBossModel purgatoryWalkingMiniBossModel, PurgatoryWalkingMiniBossView purgatoryWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(purgatoryWalkingMiniBossModel, purgatoryWalkingMiniBossView, dynamicObjectsInScene);
	}

	public PurgatoryWalkingEnemyView getPurgatoryWalkingEnemyView() {
		return purgatoryWalkingEnemyView;
	}

	public void setPurgatoryWalkingEnemyView(PurgatoryWalkingEnemyView purgatoryWalkingEnemyView) {
		this.purgatoryWalkingEnemyView = purgatoryWalkingEnemyView;
	}
	
}

