import java.util.ArrayList;
import java.util.List;

public class Requests extends RequestDonationList{
		
	//Constructor
	public Requests() {
    	super();
    }
	
	//Methods
	
	//It is valid as long as the quantity is available to the organization 
    // and if the beneficiary is entitled to it.
    public void add(Organization org, Beneficiary benefic, RequestDonation rd) {
        // availability check
        RequestDonation available = org.getCurrentDonations().get(rd.getEntity().getId());
        if (available == null)
            throw new IllegalArgumentException("Entity not available");
        if (rd.getQuantity() > available.getQuantity())
            throw new IllegalArgumentException("Not enough quantity");

        // limit check only for Material
        if (rd.getEntity() instanceof Material) {
            if (!validRequestDonation(benefic, rd))
                throw new IllegalArgumentException("Exceeds allowed limit");
        }

        super.add(rd, org);
    }

    private boolean validRequestDonation(Beneficiary benefic, RequestDonation rd) {
        Material m = (Material) rd.getEntity();
        double level1 = m.getLevel1();
        double level2 = m.getLevel2();
        double level3 = m.getLevel3();

        double alreadyReceived = 0;
        RequestDonation existing = benefic.getReceivedList().get(rd.getEntity().getId());
        if (existing != null)
            alreadyReceived = existing.getQuantity();

        double total = alreadyReceived + rd.getQuantity();
        int persons = benefic.getNoPersons();

        if (persons == 1) return total <= level1;
        else if (persons <= 4) return total <= level2;
        else return total <= level3;
    }
	
    public void commit(Organization org, Beneficiary benefic) {
        List<RequestDonation> toProcess = new ArrayList<>(getRdEntities());
        
        for (RequestDonation rd : toProcess) {
            try {
                // re-checks
                RequestDonation available = org.getCurrentDonations().get(rd.getEntity().getId());
                if (available == null)
                    throw new IllegalArgumentException("Not available");
                if (rd.getQuantity() > available.getQuantity())
                    throw new IllegalArgumentException("Not enough quantity");
                if (rd.getEntity() instanceof Material)
                    if (!validRequestDonation(benefic, rd))
                        throw new IllegalArgumentException("Exceeds limit");

                // remove from organization
                available.setQuantity(available.getQuantity() - rd.getQuantity());
                // add to receivedList
                benefic.getReceivedList().add(rd, org);
                // remove from requestList
                remove(rd.getEntity().getId());

            } catch (IllegalArgumentException e) {
                System.out.println("Skipped " + rd.getEntity().getName() + ": " + e.getMessage());
            }
        }
    }
	
}