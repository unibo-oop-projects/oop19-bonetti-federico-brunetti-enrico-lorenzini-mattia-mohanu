package ala.models;

public class BossHellLevelGeneratorModel extends NormalHellLevelGeneratorModel{
	//Attributes:
	private CerberoModel cerberoModel;
	
	private DrawHellBossModel drawBossHellModel;
	
	//Constructor:
	public BossHellLevelGeneratorModel(int lvlNumber) {
		super(lvlNumber);
		this.cerberoModel = new CerberoModel();//Used to have a proper object reference instead of nullPointerException.
		this.drawBossHellModel = new DrawHellBossModel(lvlNumber, this.cerberoModel);
	}

	//Getters&Setters:
	public CerberoModel getCerberoModel() {
		return cerberoModel;
	}

	public DrawHellBossModel getDrawBossHellModel() {
		return drawBossHellModel;
	}
}
