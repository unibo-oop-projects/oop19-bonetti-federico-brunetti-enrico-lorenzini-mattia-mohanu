package ala.views;

import ala.models.NormalPurgatoryLevelGeneratorModel;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * NormalPurgatoryLevelGeneratorView class
 * 
 */
public class NormalPurgatoryLevelGeneratorView extends LevelGeneratorPatternView {

	//Attributes:
  	private NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelgeneratorModel;
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private PurgatoryLevelBackgroundView purgatoryLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    //Constructor:
    /**
	  * Constructor
	  * 
	  * @param sceneRoot
	  * @param gameLevelScene
	  * @param stage
	  * @param menuScene
	  * @param normalPurgatoryLevelGeneratorModel
	  * 
	  */
    public NormalPurgatoryLevelGeneratorView(Pane sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalPurgatoryLevelGeneratorModel);
    	
    	this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
    	
    	//Set up Background components:
    	purgatoryLevelBackgroundView = new PurgatoryLevelBackgroundView(getBACKGROUND_LAYER(), normalPurgatoryLevelGeneratorModel.getBackgroundPatternModel());
    }

	
    //getters&Setters:
    public NormalPurgatoryLevelGeneratorModel getnormalPurgatoryLevelGeneratorModel() {
		return normalPurgatoryLevelgeneratorModel;
	}

	public void setnormalPurgatoryLevelGeneratorModel(NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
		this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
	}


	public PurgatoryLevelBackgroundView getPurgatoryLevelBackgroundView() {
		return purgatoryLevelBackgroundView;
	}

}
