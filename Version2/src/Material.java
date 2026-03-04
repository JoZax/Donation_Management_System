
public class Material extends Entity{
	
	//Meloi-Pedia Klasis
	private final double level1;
	private final double level2;
	private final double level3;
	
	
	//Constructors
	public Material(String name,String description,int id,double level1,double level2,double level3){
		 super(name, description, id);

		 if(level1 < 0 || level2 < 0 || level3 < 0)
            throw new IllegalArgumentException("Levels must be non-negative");

		this.level1=level1;
		this.level2=level2;
		this.level3=level3;
	}

	//Methods
	// Getters για τα levels
    public double getLevel1() { return level1; }
    public double getLevel2() { return level2; }
    public double getLevel3() { return level3; }

	@Override
	public String getDetails() {
		return 	"Type: Material\n" +
				"Level1:"+level1+"\n"+
				"Level2:"+level2+"\n"+
				"Level3:"+level3+"\n";
	}
	
	@Override
	public String getType() {
		return "Material";
	}
	
}
