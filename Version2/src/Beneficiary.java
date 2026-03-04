public class Beneficiary extends User{
   
	private int noPersons;
    private RequestDonationList receivedList;
    private Requests requestList;
	
	//Constructor with  default 1 person
	public Beneficiary(String name, String phone) {
        super(name, phone);
        this.noPersons = 1;
        this.receivedList = new RequestDonationList();
        this.requestList = new Requests();
    }

	// Constructor with default number person
	public Beneficiary(String name, String phone, int noPersons) {
        super(name, phone);

		if (noPersons <= 0) {
        throw new IllegalArgumentException("Number of persons must be positive");
    }
        this.noPersons = noPersons;
        this.receivedList = new RequestDonationList();
        this.requestList = new Requests();
    }
	
	
	//Methods
	@Override
    public String toString() {
        return super.toString() + " [Beneficiary, Persons: " + noPersons + "]";
    }

    //Getters
    public int getNoPersons() {
        return noPersons;
    }

    public RequestDonationList getReceivedList() {
        return receivedList;
    }

    public Requests getRequestList() {
        return requestList;
    }

    // Wrappers for methods of requestList
    public void addRequest(RequestDonation r, Organization org) {
        requestList.add(org, this, r);
    }

    public void removeRequest(int id) {
        requestList.remove(id);
    }

    public void modifyRequest(int id, double quant) {
        requestList.modify(id, quant);
    }

    public void commitRequests(Organization org) {
        requestList.commit(org, this);
    }

    public void monitorRequests() {
        requestList.monitor();
    }

    // Wrappers για receivedList
    public void monitorReceived() {
        receivedList.monitor();
    }

    public void resetReceived() {
        receivedList.reset();
    }
	
}
