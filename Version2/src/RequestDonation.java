
public class RequestDonation {
	
	
    //represent The request for an (entity)
    //and the (quantity) for it
    private final Entity entity;
    private double quantity;

    // Constructor
    public RequestDonation(Entity entity, double quantity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.entity = entity;
        this.quantity = quantity;
    }
	

	//Methods
	// Getters / Setters
    public void setQuantity(double quantity) {
        if (quantity < 0)
            throw new IllegalArgumentException("Quantity cannot be negative");
        this.quantity = quantity;
    }
    public Entity getEntity() {return entity;}
    public double getQuantity() {return quantity;}

	//Comparison of two RequestDonation objects 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RequestDonation other = (RequestDonation) obj;
        return this.entity.getId() == other.entity.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(entity.getId());
    }

    @Override
    public String toString() {
        return entity.getName() + " | Quantity: " + quantity;
    }

}
