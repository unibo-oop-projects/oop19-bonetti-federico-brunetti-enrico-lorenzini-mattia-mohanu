package ala.views;

import ala.models.CainoModel;
import ala.models.MoonModel;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

public class CainoView implements Boss {
	private final static Image imgCainoCalmPoseLeft = new Image(MicheleView.class.getResource("/cainoCalmPoseLeft.gif").toExternalForm()); 
	private final static Image imgCainoAttackLeft = new Image(MicheleView.class.getResource("/cainoAttackLeft.gif").toExternalForm());
	private final static Image imgCainoKnockBackLeft = new Image(MicheleView.class.getResource("/cainoKnockBackLeft.gif").toExternalForm());
	private final static Image imgCainoCalmPoseRight = new Image(MicheleView.class.getResource("/cainoCalmPoseRight.gif").toExternalForm());
	private final static Image imgCainoAttackRight = new Image(MicheleView.class.getResource("/cainoAttackRight.gif").toExternalForm());
	private final static Image imgCainoKnockBackRight = new Image(MicheleView.class.getResource("/cainoKnockBackRight.gif").toExternalForm());
	
	private Thread thread;
	
	private CainoVisualEntity caino;
	private MoonView moonView;
	
	private CainoModel cainoModel;
	
	public CainoView(Pane cainoLayer, CainoModel cainoModel, Pane moonLayer, MoonModel moonModel, BossHealthView cerberoHealthBar) {
		this.caino = new CainoVisualEntity(cainoLayer, imgCainoCalmPoseLeft, cainoModel);
		this.cainoModel = cainoModel;
		
		this.moonView = new MoonView(moonLayer, moonModel);
	}
	
	@Override
	public void run() {
		
	}
	
	public CainoVisualEntity getCainoVisualEntity() {
		return caino;
	}

	public MoonView getMoonView() {
		return moonView;
	}
}
