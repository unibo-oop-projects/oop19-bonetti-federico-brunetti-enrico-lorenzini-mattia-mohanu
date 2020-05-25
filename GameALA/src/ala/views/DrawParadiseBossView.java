package ala.views;

import ala.models.DrawParadiseBossModel;
import javafx.scene.layout.Pane;

public class DrawParadiseBossView {

	//Attributes:
		private final static double HEALTH_BAR_WIDTH = 140;//DEVONO STARENEL MODEL
		private final static double HEALTH_BAR_HEIGHT = 50;
		
		private DrawParadiseBossModel drawParadiseBossModel;
		
		private MicheleView micheleView;
		
		//Costructor:
		public DrawParadiseBossView(DrawParadiseBossModel drawParadiseBossModel, Pane BOSS_LAYER, Pane FIREBALL_LAYER, Pane MICHELE_HEALTH_LAYER, MicheleView micheleView) {
			this.drawParadiseBossModel = drawParadiseBossModel;
			
			this.micheleView = micheleView;
			
			this.micheleView = new MicheleView(BOSS_LAYER, this.drawParadiseBossModel.getMicheleModel(), new FireBallView(FIREBALL_LAYER, this.drawParadiseBossModel.getMicheleModel().getFireBallModel()), new BossHealthView(MICHELE_HEALTH_LAYER, HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT));
		}

		//Getters:
		public DrawParadiseBossModel getDrawParadiseBossModel() {
			return drawParadiseBossModel;
		}

		public MicheleView getMicheleView() {
			return micheleView;
		}

}
