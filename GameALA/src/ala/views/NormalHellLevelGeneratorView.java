package ala.views;

import ala.models.NormalHellLevelGeneratorModel;
import ala.models.PlatformModel;
import ala.models.ParadiseShootingEnemyModel;
import ala.models.ParadiseWalkingEnemyModel;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NormalHellLevelGeneratorView extends LevelGeneratorPatternView{

	//Attributes:
  	private NormalHellLevelGeneratorModel normalHellLevelgeneratorModel;
    //Lucifer variables:
    private LuciferBasicView luciferView;
    
  
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private HellLevelBackgroundView hellLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    public NormalHellLevelGeneratorView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalHellLevelGeneratorModel normalHellLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalHellLevelGeneratorModel);
    	
    	this.normalHellLevelgeneratorModel = normalHellLevelGeneratorModel;
    	//Set up Background components:
    	hellLevelBackgroundView = new HellLevelBackgroundView(getBACKGROUND_LAYER(), normalHellLevelGeneratorModel.getBackgroundPatternModel());
    	
    	//Set up starting Platform View component:
    	getStaticObjectsInSceneViews().add(new HellPlatformView(getSCENARIO_LAYER(), (PlatformModel)normalHellLevelGeneratorModel.getStaticObjectsInSceneModels().get(0)));//This will be a method that generate every platforms on the level.
            	
    	//Set up Lucifer View components:
    	this.luciferView = new LuciferBasicView(getLUCIFER_LAYER(), this.normalHellLevelgeneratorModel.getLuciferModel());
    	
    	//Set up enemies components: this is just for testing, the final way should be dynamically generated.
    	//getStandardEnemyViews().add(new ParadiseShootingEnemyView(getENEMIES_LAYER(), (ShootingEnemyModel)this.normalHellLevelgeneratorModel.getStandardEnemyModels().get(0)));
    	getStandardEnemyViews().add(new ParadiseWalkingEnemyView(getENEMIES_LAYER(), (ParadiseWalkingEnemyModel)this.normalHellLevelgeneratorModel.getStandardEnemyModels().get(0)));

    }

	
    //getters&Setters:
    public NormalHellLevelGeneratorModel getNormalHellLevelgeneratorModel() {
		return normalHellLevelgeneratorModel;
	}

	public void setNormalHellLevelgeneratorModel(NormalHellLevelGeneratorModel normalHellLevelgeneratorModel) {
		this.normalHellLevelgeneratorModel = normalHellLevelgeneratorModel;
	}

	public LuciferBasicView getLuciferView() {
		return luciferView;
	}

	public void setLuciferView(LuciferBasicView luciferView) {
		this.luciferView = luciferView;
	}

	public HellLevelBackgroundView getHellLevelBackgroundView() {
		return hellLevelBackgroundView;
	}

	public void setHellLevelBackgroundView(HellLevelBackgroundView hellLevelBackgroundView) {
		this.hellLevelBackgroundView = hellLevelBackgroundView;
	}

    

}
