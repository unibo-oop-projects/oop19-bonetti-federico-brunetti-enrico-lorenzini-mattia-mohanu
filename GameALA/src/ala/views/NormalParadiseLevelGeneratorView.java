package ala.views;

import ala.models.NormalParadiseLevelGeneratorModel;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * NormalParadiseLevelGeneratorView class
 * 
 */
public class NormalParadiseLevelGeneratorView extends LevelGeneratorPatternView {

	//Attributes:
  	private NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel;
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private ParadiseLevelBackgroundView paradiseLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    //Constructor:
    /**
	  * Constructor
	  * 
	  * @param sceneRoot
	  * @param gameLevelScene
	  * @param stage
	  * @param menuScene
	  * @param normalParadiseLevelGeneratorModel
	  * 
	  */
    public NormalParadiseLevelGeneratorView(Pane sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalParadiseLevelGeneratorModel);
    	
    	this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
    	//Set up Background components:
    	paradiseLevelBackgroundView = new ParadiseLevelBackgroundView(getBACKGROUND_LAYER(), normalParadiseLevelGeneratorModel.getBackgroundPatternModel());
    }

	
    //getters&Setters:
	public NormalParadiseLevelGeneratorModel getNormalParadiseLevelGeneratorModel() {
		return normalParadiseLevelGeneratorModel;
	}

	public void setNormalParadiseLevelGeneratorModel(NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel) {
		this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
	}


	public ParadiseLevelBackgroundView getParadiseLevelBackgroundView() {
		return paradiseLevelBackgroundView;
	}
}
