package ala.views;

import ala.models.NormalPurgatoryLevelGeneratorModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NormalPurgatoryLevelGeneratorView extends LevelGeneratorPatternView {

	//Attributes:
  	private NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelgeneratorModel;
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private HellLevelBackgroundView hellLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    public NormalPurgatoryLevelGeneratorView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalPurgatoryLevelGeneratorModel);
    	
    	this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
    	
    	//Set up Background components:
    	hellLevelBackgroundView = new HellLevelBackgroundView(getBACKGROUND_LAYER(), normalPurgatoryLevelGeneratorModel.getBackgroundPatternModel());
    	
    }

	
    //getters&Setters:
    public NormalPurgatoryLevelGeneratorModel getnormalPurgatoryLevelGeneratorModel() {
		return normalPurgatoryLevelgeneratorModel;
	}

	public void setnormalPurgatoryLevelGeneratorModel(NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
		this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
	}

	public HellLevelBackgroundView getHellLevelBackgroundView() {
		return hellLevelBackgroundView;
	}

	public void setHellLevelBackgroundView(HellLevelBackgroundView hellLevelBackgroundView) {
		this.hellLevelBackgroundView = hellLevelBackgroundView;
	}

    
}
