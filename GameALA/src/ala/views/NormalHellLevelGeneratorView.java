package ala.views;

import ala.models.NormalHellLevelGeneratorModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NormalHellLevelGeneratorView extends LevelGeneratorPatternView{

	//Attributes:
  	private NormalHellLevelGeneratorModel normalHellLevelgeneratorModel;
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private HellLevelBackgroundView hellLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    public NormalHellLevelGeneratorView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalHellLevelGeneratorModel normalHellLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalHellLevelGeneratorModel);
    	
    	this.normalHellLevelgeneratorModel = normalHellLevelGeneratorModel;
    	//Set up Background components:
    	hellLevelBackgroundView = new HellLevelBackgroundView(getBACKGROUND_LAYER(), normalHellLevelGeneratorModel.getBackgroundPatternModel());
    	
    	//Set up Lucifer View components:
    	
    }

	
    //getters&Setters:
    public NormalHellLevelGeneratorModel getNormalHellLevelgeneratorModel() {
		return normalHellLevelgeneratorModel;
	}

	public void setNormalHellLevelgeneratorModel(NormalHellLevelGeneratorModel normalHellLevelgeneratorModel) {
		this.normalHellLevelgeneratorModel = normalHellLevelgeneratorModel;
	}

	public HellLevelBackgroundView getHellLevelBackgroundView() {
		return hellLevelBackgroundView;
	}

	public void setHellLevelBackgroundView(HellLevelBackgroundView hellLevelBackgroundView) {
		this.hellLevelBackgroundView = hellLevelBackgroundView;
	}
}
