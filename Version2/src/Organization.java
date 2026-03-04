import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Organization {
	//Meloi-Pedia klasis
	private String name;
	private Admin admin;
	
	//Available offers and quantities
    private RequestDonationList currentDonations;
	
	//List of items that can be distributed to Beneficiaries
    private List<Entity> entityList;

	//List of Donators, Beneficiaries
	private List<Donator> donatorList;
    private List<Beneficiary> beneficiaryList;
	
	//Constrauctor
	public Organization(){
		this.currentDonations = new RequestDonationList();
        this.entityList = new ArrayList<>();
        this.donatorList = new ArrayList<>();
        this.beneficiaryList = new ArrayList<>();
	}
	
	public Organization(String name,Admin admin){
		this();
		this.name=name;
		this.admin=admin;
	}
	
	
	//Methods
	// Getters / Setters
	public void setAdmin(Admin admin){this.admin=admin;}
	
	public Admin getAdmin() {return admin;}
	public String getName() {return name;}
	
	public RequestDonationList getCurrentDonations() {return currentDonations;}
    public List<Entity> getEntityList() {return entityList;}

	public List<Donator> getDonatorList() {return donatorList;}
	public List<Beneficiary> getBeneficiaryList() {return beneficiaryList;}

	//===============
	//Entity Methods
	//===============
	public void addEntity(Entity entity) {
		if (containsEntity(entity.getId())) {
			throw new IllegalArgumentException("Entity already exists: " + entity.getName());
		}
		entityList.add(entity);
	}

	public boolean containsEntity(int id) {
        for (Entity e : entityList) {
            if (e.getId() == id) {
                return true;
            }
        }
        return false;
    }

	public void removeEntity(Admin caller, Entity entity) {
		if (caller == null || !caller.isAdmin())
			throw new IllegalArgumentException("Only admin can remove entities");
		entityList.remove(entity);
	}	
	

	public void listEntities() {
		System.out.println("\n--- Materials ---");
			for (Entity e : entityList) {
				if (e instanceof Material) {
					RequestDonation rd = currentDonations.get(e.getId());
					double qty = (rd != null) ? rd.getQuantity() : 0;
					System.out.println(e.getName() + " (Available: " + qty + ")");
				}
			}

		System.out.println("\n--- Service ---");
			for (Entity e : entityList) {
				if (e instanceof Service) {
					RequestDonation rd = currentDonations.get(e.getId());
					double qty = (rd != null) ? rd.getQuantity() : 0;
					System.out.println(e.getName() + " (Available: " + qty + ")");
				}
			}
	}
	//===============
	// Donator Methods
	//===============
	public void insertDonator(Donator don) {
		if (donatorList.contains(don))
			throw new IllegalArgumentException("Donator already exists");
		donatorList.add(don);
	}

    public void removeDonator(Donator don) {
        donatorList.remove(don);
    }

    public void listDonators() {
        for (Donator d : donatorList) {
            System.out.println("Name: " + d.getName() +" | Phone: " + d.getPhone());
        }
    }

	//===============
	// Beneficiary Methods
	//===============
	public void insertBeneficiary(Beneficiary ben) {
		if (beneficiaryList.contains(ben))
			throw new IllegalArgumentException("Beneficiary already exists");
		beneficiaryList.add(ben);
	}

    public void removeBeneficiary(Beneficiary ben) {
        beneficiaryList.remove(ben);
    }

    public void listBeneficiaries() {

        for (Beneficiary b : beneficiaryList) {

            System.out.println("Name: " + b.getName() + " | Phone: " + b.getPhone());

            b.getReceivedList().monitor();

            System.out.println("----------------------");
        }
    }
	
}
