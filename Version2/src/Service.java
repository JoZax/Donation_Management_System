
public class Service extends Entity {
	
	
	//Constructors
	public Service(String name,String description,int id){
		super(name, description, id);
	}
	
	//Methods
	@Override
	public String getDetails(){
		return "Type: Service\n";
	}

	@Override 
	public String getType() {
		return "Service";
	}
}
