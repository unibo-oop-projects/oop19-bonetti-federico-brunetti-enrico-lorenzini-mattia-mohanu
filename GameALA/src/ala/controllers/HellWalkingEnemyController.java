package ala.controllers;

import java.util.List;

import ala.models.HellWalkingEnemyModel;
import ala.models.HellWalkingMiniBossModel;
import ala.views.HellWalkingEnemyView;
import ala.views.HellWalkingMiniBossView;

public class HellWalkingEnemyController extends StandardEnemyController {

	private HellWalkingEnemyView hellWalkingEnemyView;
	
	private boolean attack;
	private int counter;
		
	public HellWalkingEnemyController(HellWalkingEnemyModel hellWalkingEnemyModel, HellWalkingEnemyView hellWalkingEnemyView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellWalkingEnemyModel, hellWalkingEnemyView, dynamicObjectsInScene);
		this.hellWalkingEnemyView = hellWalkingEnemyView;
		this.hellWalkingEnemyView.hellEnemyWalking();
		this.attack = false;
		this.counter = 0;
	}
	
	public void walkingEnemyAttack() {
		if(this.attack) {
			if(this.counter == 0) {
				this.attack = true;
				this.hellWalkingEnemyView.hellEnemyAttack();
			}
			this.counter++;
			if(this.counter == 60) {
				this.attack = false;
				this.counter = 0;
				this.hellWalkingEnemyView.hellEnemyWalking();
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
	
	public HellWalkingEnemyController(HellWalkingMiniBossModel hellWalkingMiniBossModel, HellWalkingMiniBossView hellWalkingMiniBossView, List<DynamicGameObjectController> dynamicObjectsInScene) {
		super(hellWalkingMiniBossModel, hellWalkingMiniBossView, dynamicObjectsInScene);
	}

	public HellWalkingEnemyView getHellWalkingEnemyView() {
		return hellWalkingEnemyView;
	}

	public void setHellWalkingEnemyView(HellWalkingEnemyView hellWalkingEnemyView) {
		this.hellWalkingEnemyView = hellWalkingEnemyView;
	}
	
}

