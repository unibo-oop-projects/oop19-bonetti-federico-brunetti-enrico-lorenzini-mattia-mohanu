package ala.models;

public class BossParadiseLevelGeneratorModel extends NormalParadiseLevelGeneratorModel { 
	//Attributes:
	private MicheleModel micheleModel;
	
	private DrawParadiseBossModel drawParadiseBossModel;
	
	//Constructor:
	public BossParadiseLevelGeneratorModel(int lvlNumber) {
		super(lvlNumber);
		
		this.drawParadiseBossModel = new DrawParadiseBossModel(lvlNumber, this.micheleModel);
	}

	//Getters&Setters:
	public MicheleModel getMicheleModel() {
		return micheleModel;
	}

	public DrawParadiseBossModel getDrawParadiseBossModel() {
		return drawParadiseBossModel;
	}
}
