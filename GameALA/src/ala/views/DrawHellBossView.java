package ala.views;

import ala.models.DrawHellBossModel;
import javafx.scene.layout.Pane;

public class DrawHellBossView {

	//Attributes:
	private final static double HEALTH_BAR_WIDTH = 140;//DEVONO STARENEL MODEL
	private final static double HEALTH_BAR_HEIGHT = 50;
	
	private DrawHellBossModel drawHellbossModel;
	
	private CerberoView cerberoView;
	
	//Costructor:
	public DrawHellBossView(DrawHellBossModel drawHellbossModel, Pane BOSS_LAYER, Pane FIREBALL_CERBERO_LAYER, Pane FIRERAIN_CERBERO_LAYER, Pane HEALTH_CERBERO_LAYER, CerberoView cerberoView) {
		this.drawHellbossModel = drawHellbossModel;
		
		this.cerberoView = cerberoView;
		
		this.cerberoView = new CerberoView(BOSS_LAYER, drawHellbossModel.getCerberoModel(), new FireBallView(FIREBALL_CERBERO_LAYER, drawHellbossModel.getCerberoModel().getFireBallModel()), new FireRainView(FIRERAIN_CERBERO_LAYER, drawHellbossModel.getCerberoModel().getFireRainModel()), new BossHealthView(HEALTH_CERBERO_LAYER, HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT));
	}

	//Getters:
	public DrawHellBossModel getDrawHellbossModel() {
		return drawHellbossModel;
	}

	public CerberoView getCerberoView() {
		return cerberoView;
	}
}
