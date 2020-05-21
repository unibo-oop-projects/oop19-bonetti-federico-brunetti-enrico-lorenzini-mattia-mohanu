package ala.views;

import ala.models.NormalParadiseLevelGeneratorModel;
import ala.models.PlatformModel;
import ala.models.ParadiseShootingEnemyModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NormalParadiseLevelGeneratorView extends LevelGeneratorPatternView {

	//Attributes:
  	private NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel;
    //Lucifer variables:
    private LuciferBasicView luciferBasicView;
    
  
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private ParadiseBossBackgroundView paradiseBossBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    public NormalParadiseLevelGeneratorView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalParadiseLevelGeneratorModel);
    	
    	this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
    	//Set up Background components:
    	paradiseBossBackgroundView = new ParadiseBossBackgroundView(getBACKGROUND_LAYER(), normalParadiseLevelGeneratorModel.getBackgroundPatternModel());
    	
    	//Set up starting Platform View component:
    	getStaticObjectsInSceneViews().add(new HellPlatformView(getSCENARIO_LAYER(), (PlatformModel)normalParadiseLevelGeneratorModel.getStaticObjectsInSceneModels().get(0)));//This will be a method that generate every platforms on the level.
            	
    	//Set up Lucifer View components:
    	this.luciferBasicView = new LuciferBasicView(getLUCIFER_LAYER(), this.normalParadiseLevelGeneratorModel.getLuciferFlyModel());
    	
    	//Set up enemies components: this is just for testing, the final way should be dynamically generated.
    	//getStandardEnemyViews().add(new ParadiseShootingEnemyView(getENEMIES_LAYER(), (ShootingEnemyModel)this.normalParadiseLevelGeneratorModel.getStandardEnemyModels().get(0)));
    }

	
    //getters&Setters:
	public NormalParadiseLevelGeneratorModel getNormalParadiseLevelGeneratorModel() {
		return normalParadiseLevelGeneratorModel;
	}

	public ParadiseBossBackgroundView getParadiseBossBackgroundView() {
		return paradiseBossBackgroundView;
	}


	public void setParadiseBossBackgroundView(ParadiseBossBackgroundView paradiseBossBackgroundView) {
		this.paradiseBossBackgroundView = paradiseBossBackgroundView;
	}


	public void setNormalParadiseLevelGeneratorModel(NormalParadiseLevelGeneratorModel normalParadiseLevelGeneratorModel) {
		this.normalParadiseLevelGeneratorModel = normalParadiseLevelGeneratorModel;
	}

	public LuciferBasicView getLuciferBasicView() {
		return luciferBasicView;
	}


	public void setLuciferBasicView(LuciferBasicView luciferBasicView) {
		this.luciferBasicView = luciferBasicView;
	}
}
