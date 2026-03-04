
//Entity represents a type of donation
public abstract class Entity {
	
	private final String name;
	private final String description;
	private final int id;

	//Constructor
	public Entity(String name, String description, int id) {
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        if (description == null)
            description = "";
        if (id < 0)
            throw new IllegalArgumentException("Id must be non-negative");	
		
		this.name = name;
        this.description = description;
        this.id = id;
	
	}
	
	//Methods
	//Returns the information name, description, id
	// Getters / Setters
 
	public String getName() {return name;}
	public String getDescription() {return description;}
	public int getId() {return id;}
	

	public String getEntityInfo() {
		return "Name: "+name+"\n"+
			   "Description: "+description+"\n"+
			   "Id: "+id+"\n";			
	}

	@Override
	public String toString() {
		return getEntityInfo()+getDetails();
	}
	
	//implementation in subclass
	abstract String getDetails();
	abstract String getType(); 
	
}
