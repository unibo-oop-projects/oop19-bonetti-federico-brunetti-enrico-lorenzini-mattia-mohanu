package ala.views;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class HellBossBackgroundView extends BossBackgroundView{

	private static final Image HELL_BACKGROUND = new Image( BossBackgroundView.class.getResource( "/background.png").toExternalForm());
	
	public HellBossBackgroundView(Pane backgroundLayer) {
		super(backgroundLayer, HELL_BACKGROUND);
	}
}
