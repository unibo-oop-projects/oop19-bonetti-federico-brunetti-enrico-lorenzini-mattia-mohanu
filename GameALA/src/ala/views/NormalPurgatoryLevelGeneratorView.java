package ala.views;

import ala.models.NormalPurgatoryLevelGeneratorModel;
import ala.models.PlatformModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NormalPurgatoryLevelGeneratorView extends LevelGeneratorPatternView {

	//Attributes:
  	private NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelgeneratorModel;
    //Lucifer variables:
    private LuciferView luciferView;
    
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private PurgatoryBossBackgroundView purgatoryLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    public NormalPurgatoryLevelGeneratorView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalPurgatoryLevelGeneratorModel);
    	
    	this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
    	//Set up Background components:
    	purgatoryLevelBackgroundView = new PurgatoryBossBackgroundView(getBACKGROUND_LAYER(), normalPurgatoryLevelGeneratorModel.getBackgroundPatternModel());
    	
    	//Set up starting Platform View component:
    	getStaticObjectsInSceneViews().add(new HellPlatformView(getSCENARIO_LAYER(), (PlatformModel)normalPurgatoryLevelGeneratorModel.getStaticObjectsInSceneModels().get(0)));//This will be a method that generate every platforms on the level.
            	
    	//Set up Lucifer View components:
    	this.luciferView = new LuciferView(getLUCIFER_LAYER(), this.normalPurgatoryLevelgeneratorModel.getLuciferModel());
    	
    	//Set up enemies components: this is just for testing, the final way should be dynamically generated.
    	//getStandardEnemyViews().add(new ParadiseShootingEnemyView(getENEMIES_LAYER(), (ShootingEnemyModel)this.normalPurgatoryLevelGeneratorModel.getStandardEnemyModels().get(0)));
    	//getStandardEnemyViews().add(new ParadiseWalkingEnemyView(getENEMIES_LAYER(), (ParadiseWalkingEnemyModel)this.normalPurgatoryLevelgeneratorModel.getStandardEnemyModels().get(0)));

    }

	
    //getters&Setters:
    public NormalPurgatoryLevelGeneratorModel getnormalPurgatoryLevelGeneratorModel() {
		return normalPurgatoryLevelgeneratorModel;
	}

	public void setnormalPurgatoryLevelGeneratorModel(NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
		this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
	}

	public LuciferView getLuciferView() {
		return luciferView;
	}

	public void setLuciferView(LuciferView luciferView) {
		this.luciferView = luciferView;
	}


	public PurgatoryBossBackgroundView getPurgatoryLevelBackgroundView() {
		return purgatoryLevelBackgroundView;
	}
    
}
