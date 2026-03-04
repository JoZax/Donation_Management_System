public class Donator extends User{
	
    //List of items that the Donor wishes to offer
	private Offers offersList;

	//Constructor
	public Donator(String name, String phone) {
        super(name, phone);
        this.offersList = new Offers();
    }
	
	//Methods
    @Override
    public String toString() {
        return super.toString() + " (Donator)";
    }

	//Wrappers for methods of offersList
	public void add(RequestDonation r, Organization org) {
        offersList.add(r, org);
    }

    public void remove(int id) {
        offersList.remove(id);
    }

    public void monitor() {
        offersList.monitor();
    }

    public void reset() {
        offersList.reset();
    }

    public void modify(RequestDonation r, double quant) {
        offersList.modify(r.getEntity().getId(), quant);
    }

    public void commit(Organization org) {
        offersList.commit(org);
    }

    public Offers getOffersList() {
        return offersList;
    }
	
	
}
