import java.util.ArrayList;
import java.util.List;

//Collection of RequestDonation objects
public class RequestDonationList {
	
	//Fields
    private List<RequestDonation> rdEntities;
	
	//Constructors
	public RequestDonationList(){
        this.rdEntities = new ArrayList<>();
	}
	
	//Methods
    // Getters / Setters
    public List<RequestDonation> getRdEntities() {return rdEntities;}
	
    //Returns a specific RequestDonation object
	public RequestDonation get(int id) {
        for (RequestDonation rd : rdEntities) {
            if (rd.getEntity().getId() == id) {
                return rd;
            }
        }
        return null;
    }

    public void add(RequestDonation rd, Organization org) {
        //Check for an existing request in @rdEntities        
        if (!org.containsEntity(rd.getEntity().getId())) {
            throw new IllegalArgumentException("Entity not found in organization");
        }

        RequestDonation existing = get(rd.getEntity().getId());

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + rd.getQuantity());
        } else {
            rdEntities.add(rd);
        }
    }


	// Subtraction based on id
	public void remove(int id) {
        RequestDonation existing = get(id);
        if (existing != null) {
            rdEntities.remove(existing);
        }
    }
	//For an object it modifies the quantity
	public void modify(int id, double quantity) {
        RequestDonation existing = get(id);
        if (existing != null) {
            existing.setQuantity(quantity);
        }
    }
	//Displays all items found in the entity array, including their names and quantities.
	public void monitor() {
        if (rdEntities.isEmpty()) {
            System.out.println("No entries found.");
            return;
        }

        for (RequestDonation rd : rdEntities) {
            System.out.println(rd);
        }
    }
	//Removes all items from the list
	public void reset() {
		rdEntities.clear();
	}

}
