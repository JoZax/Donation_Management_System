public class Admin extends User {

    private final boolean isAdmin;

    public Admin(String name, String phone) {
        super(name, phone);
        this.isAdmin = true;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    @Override
    public String toString() {
        return super.toString() + " (Admin)";
    }
}
