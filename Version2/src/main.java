public class main {
    public static void main(String[] args) {

        // Create Admin and Organization
        Admin admin = new Admin("MariaJohn", "1070910533");
        Organization org = new Organization("Ontokentrikos", admin);

        // Create users
        Donator d = new Donator("Donator", "0123456789");
        Beneficiary b1 = new Beneficiary("Beneficiary1", "1234567890", 2); // 2 άτομα
        Beneficiary b2 = new Beneficiary("Beneficiary2", "2345678901", 6); // 6 άτομα

        org.insertDonator(d);
        org.insertBeneficiary(b1);
        org.insertBeneficiary(b2);

        // Data initialization
        initializeData(org);

        // Launch menu
        Menu menu = new Menu(org);
        menu.start();
    }

    private static void initializeData(Organization org) {

        // === Entities ===
        Material milk  = new Material("Milk",  "Liquid food", 0, 1.0, 2.0, 5.0);
        Material sugar = new Material("Sugar", "Solid food",  1, 0.5, 1.5, 3.0);
        Material rice  = new Material("Rice",  "Solid food",  2, 1.2, 2.5, 4.0);

        Service medical = new Service("MedicalSupport", "Medical services",  3);
        Service nursery = new Service("NurserySupport", "Care staff",        4);
        Service baby    = new Service("BabySitting",    "Baby care",         5);

        org.addEntity(milk);
        org.addEntity(sugar);
        org.addEntity(rice);
        org.addEntity(medical);
        org.addEntity(nursery);
        org.addEntity(baby);

        // === Donator offers → commit to organization ===
        Donator d = org.getDonatorList().get(0);
        d.add(new RequestDonation(milk,    10.0), org);
        d.add(new RequestDonation(sugar,    8.0), org);
        d.add(new RequestDonation(rice,     6.0), org);
        d.add(new RequestDonation(medical,  5.0), org);
        d.add(new RequestDonation(nursery,  3.0), org);
        d.add(new RequestDonation(baby,     4.0), org);
        d.commit(org); // moving to currentDonations

        // === Requests for b1 (2 persons → level2) ===
        // Test a normal request
        Beneficiary b1 = org.getBeneficiaryList().get(0);
        b1.getRequestList().add(org, b1, new RequestDonation(milk,    1.5));
        b1.getRequestList().add(org, b1, new RequestDonation(sugar,   1.0));
        b1.getRequestList().add(org, b1, new RequestDonation(medical, 2.0));

        // === Requests for b2 (6 persons → level3) ===
        Beneficiary b2 = org.getBeneficiaryList().get(1);
        b2.getRequestList().add(org, b2, new RequestDonation(rice,    3.0));
        b2.getRequestList().add(org, b2, new RequestDonation(nursery, 2.0));
        b2.getRequestList().add(org, b2, new RequestDonation(baby,    1.0));
    }
}