
// Total items that the Donor intends to donate

public class Offers extends RequestDonationList{
	
	//Constructors
	public Offers() {
        super();
    }

	//Methods
	//Updates the organization's events
    //Transfers Offers to the organization
	public void commit(Organization org) {
        RequestDonationList current =org.getCurrentDonations();
        for (RequestDonation rd : getRdEntities()) {
            current.add(rd, org);
        }
        // Clear offers list
        reset();
    }
	
}
