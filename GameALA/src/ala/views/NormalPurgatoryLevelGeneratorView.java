package ala.views;

import ala.models.NormalPurgatoryLevelGeneratorModel;
<<<<<<< HEAD
=======
import ala.models.PlatformModel;
>>>>>>> eac7165c79a7045c15224432deb9b4949dee964c
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NormalPurgatoryLevelGeneratorView extends LevelGeneratorPatternView {

	//Attributes:
  	private NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelgeneratorModel;
    
    //private BossBackgroundView bossBackgroundView; da mettere nel boss
    private PurgatoryBossBackgroundView purgatoryLevelBackgroundView;//Da implementare. sarà identica al background del boss ma si 
                                                            //potrà muovere quindi sara dinamica in vosta dello scorrimento del livello.

    public NormalPurgatoryLevelGeneratorView(Group sceneRoot, Scene gameLevelScene, Stage stage, Scene menuScene, NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
    	super(sceneRoot, gameLevelScene, stage, menuScene, normalPurgatoryLevelGeneratorModel);
    	
    	this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
    	
    	//Set up Background components:
    	purgatoryLevelBackgroundView = new PurgatoryBossBackgroundView(getBACKGROUND_LAYER(), normalPurgatoryLevelGeneratorModel.getBackgroundPatternModel());
    	
    }

	
    //getters&Setters:
    public NormalPurgatoryLevelGeneratorModel getnormalPurgatoryLevelGeneratorModel() {
		return normalPurgatoryLevelgeneratorModel;
	}

	public void setnormalPurgatoryLevelGeneratorModel(NormalPurgatoryLevelGeneratorModel normalPurgatoryLevelGeneratorModel) {
		this.normalPurgatoryLevelgeneratorModel = normalPurgatoryLevelGeneratorModel;
	}

<<<<<<< HEAD
	public HellLevelBackgroundView getHellLevelBackgroundView() {
		return hellLevelBackgroundView;
	}
=======
	public LuciferView getLuciferView() {
		return luciferView;
	}

	public void setLuciferView(LuciferView luciferView) {
		this.luciferView = luciferView;
	}

>>>>>>> eac7165c79a7045c15224432deb9b4949dee964c

	public PurgatoryBossBackgroundView getPurgatoryLevelBackgroundView() {
		return purgatoryLevelBackgroundView;
	}
    
}
