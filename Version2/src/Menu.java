import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {

    private Organization org;
    private Scanner scanner;

    public Menu(Organization org) {
        this.org = org;
        this.scanner = new Scanner(System.in);
    }

    // Helper για ασφαλή ανάγνωση int
    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    // Εκκίνηση εφαρμογής
    public void start() {
        while (true) {
            User user = login();
            if (user == null) continue;
            userMenu(user);
        }
    }

    // Login / Registration
    private User login() {
        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        if (org.getAdmin() != null && org.getAdmin().getPhone().equals(phone))
            return org.getAdmin();

        for (Donator d : org.getDonatorList())
            if (d.getPhone().equals(phone)) return d;

        for (Beneficiary b : org.getBeneficiaryList())
            if (b.getPhone().equals(phone)) return b;

        System.out.println("User not found. Register?");
        System.out.println("1. Donator");
        System.out.println("2. Beneficiary");
        System.out.println("0. Cancel");
        int choice = readInt();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter your name: ");
                String dName = scanner.nextLine();
                Donator dNew = new Donator(dName, phone);
                org.insertDonator(dNew);
                return dNew;
            }
            case 2 -> {
                System.out.print("Enter your name: ");
                String bName = scanner.nextLine();
                System.out.print("Number of persons in family: ");
                int persons = readInt();
                Beneficiary bNew = new Beneficiary(bName, phone, persons);
                org.insertBeneficiary(bNew);
                return bNew;
            }
            default -> {
                System.out.println("Registration canceled.");
                return null;
            }
        }
    }

    private void userMenu(User user) {
        if (user instanceof Admin a) adminMenu(a);
        else if (user instanceof Donator d) donatorMenu(d);
        else if (user instanceof Beneficiary b) beneficiaryMenu(b);
    }

    // ===========================
    // Donator Menu
    // ===========================
    private void donatorMenu(Donator d) {
        int choice;
        do {
            System.out.println("\n===== Donator Menu =====");
            System.out.println("Welcome, " + d.getName());
            System.out.println("Organization: " + org.getName());
            System.out.println("1. Add Offer");
            System.out.println("2. Show Offers");
            System.out.println("3. Commit Offers");
            System.out.println("4. Logout");
            System.out.println("0. Exit");
            choice = readInt();

            switch (choice) {
                case 1 -> addOfferMenu(d);
                case 2 -> showOffersMenu(d);
                case 3 -> {
                    d.commit(org);
                    System.out.println("Offers committed to organization.");
                }
                case 4 -> {
                    System.out.println("Logging out...");
                    return;
                }
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }
        } while (true);
    }

    private void addOfferMenu(Donator d) {
        do {
            System.out.println("\n--- Add Offer ---");
            System.out.println("1. Material");
            System.out.println("2. Service");
            System.out.println("0. Go Back");
            int catChoice = readInt();
            if (catChoice == 0) return;

            List<Entity> list = new ArrayList<>();
            for (Entity e : org.getEntityList()) {
                if (catChoice == 1 && e instanceof Material) list.add(e);
                if (catChoice == 2 && e instanceof Service) list.add(e);
            }

            if (list.isEmpty()) {
                System.out.println("No entities found in this category.");
                continue;
            }

            do {
                System.out.println("\nSelect entity to offer:");
                for (int i = 0; i < list.size(); i++) {
                    RequestDonation rd = org.getCurrentDonations().get(list.get(i).getId());
                    double qty = (rd != null) ? rd.getQuantity() : 0;
                    System.out.println((i + 1) + ". " + list.get(i).getName() + " (Available: " + qty + ")");
                }
                System.out.println("0. Go Back");
                int entChoice = readInt();
                if (entChoice == 0) break;
                entChoice -= 1;

                if (entChoice < 0 || entChoice >= list.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                Entity selected = list.get(entChoice);
                System.out.println(selected); // εμφάνιση πλήρων πληροφοριών
                System.out.print("Do you want to offer this? (y/n): ");
                String confirm = scanner.nextLine();
                if (!confirm.equalsIgnoreCase("y")) continue;

                System.out.print("Enter quantity: ");
                double qty = Double.parseDouble(scanner.nextLine());

                try {
                    d.add(new RequestDonation(selected, qty), org);
                    System.out.println("Offer added successfully.");
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } while (true);

        } while (true);
    }

    private void showOffersMenu(Donator d) {
        do {
            System.out.println("\n--- Show Offers ---");
            List<RequestDonation> offers = d.getOffersList().getRdEntities();

            if (offers.isEmpty()) {
                System.out.println("No offers at the moment.");
                return;
            }

            for (int i = 0; i < offers.size(); i++)
                System.out.println((i + 1) + ". " + offers.get(i));

            System.out.println("--- Options ---");
            System.out.println("Select offer number to modify/remove");
            System.out.println("0. Go Back");
            int choice = readInt();
            if (choice == 0) return;
            choice -= 1;

            if (choice < 0 || choice >= offers.size()) {
                System.out.println("Invalid selection.");
                continue;
            }

            RequestDonation selected = offers.get(choice);
            System.out.println("1. Remove  2. Modify  0. Back");
            int action = readInt();

            if (action == 1) {
                d.remove(selected.getEntity().getId());
                System.out.println("Offer removed.");
            } else if (action == 2) {
                System.out.print("New quantity: ");
                double qty = Double.parseDouble(scanner.nextLine());
                d.modify(selected, qty);
                System.out.println("Offer updated.");
            }

        } while (true);
    }

    // ===========================
    // Beneficiary Menu
    // ===========================
    private void beneficiaryMenu(Beneficiary b) {
        int choice;
        do {
            System.out.println("\n===== Beneficiary Menu =====");
            System.out.println("Welcome, " + b.getName());
            System.out.println("Organization: " + org.getName());
            System.out.println("1. Add Request");
            System.out.println("2. Show Requests");
            System.out.println("3. Commit Requests");
            System.out.println("4. Logout");
            System.out.println("0. Exit");
            choice = readInt();

            switch (choice) {
                case 1 -> addRequestMenu(b);
                case 2 -> showRequestsMenu(b);
                case 3 -> {
                    b.getRequestList().commit(org, b);
                    System.out.println("Requests processed.");
                }
                case 4 -> {
                    System.out.println("Logging out...");
                    return;
                }
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }
        } while (true);
    }

    private void addRequestMenu(Beneficiary b) {
        do {
            System.out.println("\n--- Add Request ---");
            System.out.println("1. Material");
            System.out.println("2. Service");
            System.out.println("0. Go Back");
            int catChoice = readInt();
            if (catChoice == 0) return;

            List<Entity> list = new ArrayList<>();
            for (Entity e : org.getEntityList()) {
                if (catChoice == 1 && e instanceof Material) list.add(e);
                if (catChoice == 2 && e instanceof Service) list.add(e);
            }

            if (list.isEmpty()) {
                System.out.println("No entities found in this category.");
                continue;
            }

            do {
                System.out.println("\nSelect entity to request:");
                for (int i = 0; i < list.size(); i++) {
                    RequestDonation rd = org.getCurrentDonations().get(list.get(i).getId());
                    double qty = (rd != null) ? rd.getQuantity() : 0;
                    System.out.println((i + 1) + ". " + list.get(i).getName() + " (Available: " + qty + ")");
                }
                System.out.println("0. Go Back");
                int entChoice = readInt();
                if (entChoice == 0) break;
                entChoice -= 1;

                if (entChoice < 0 || entChoice >= list.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                Entity selected = list.get(entChoice);
                System.out.println(selected);
                System.out.print("Enter quantity: ");
                double qty = Double.parseDouble(scanner.nextLine());

                try {
                    b.getRequestList().add(org, b, new RequestDonation(selected, qty));
                    System.out.println("Request added successfully.");
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } while (true);

        } while (true);
    }

    private void showRequestsMenu(Beneficiary b) {
        do {
            System.out.println("\n--- Show Requests ---");
            List<RequestDonation> requests = b.getRequestList().getRdEntities();

            if (requests.isEmpty()) {
                System.out.println("No requests at the moment.");
                return;
            }

            for (int i = 0; i < requests.size(); i++)
                System.out.println((i + 1) + ". " + requests.get(i));

            System.out.println("Select request number to modify/remove");
            System.out.println("0. Go Back");
            int choice = readInt();
            if (choice == 0) return;
            choice -= 1;

            if (choice < 0 || choice >= requests.size()) {
                System.out.println("Invalid selection.");
                continue;
            }

            RequestDonation selected = requests.get(choice);
            System.out.println("1. Remove  2. Modify  0. Back");
            int action = readInt();

            if (action == 1) {
                b.getRequestList().remove(selected.getEntity().getId());
                System.out.println("Request removed.");
            } else if (action == 2) {
                System.out.print("New quantity: ");
                double qty = Double.parseDouble(scanner.nextLine());
                try {
                    b.getRequestList().modify(selected.getEntity().getId(), qty);
                    System.out.println("Request updated.");
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

        } while (true);
    }

    // ===========================
    // Admin Menu
    // ===========================
    private void adminMenu(Admin a) {
        int choice;
        do {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("Welcome, Admin " + a.getName());
            System.out.println("1. View Entities");
            System.out.println("2. Monitor Organization");
            System.out.println("3. Reset All Beneficiary Lists");
            System.out.println("4. Logout");
            System.out.println("0. Exit");
            choice = readInt();

            switch (choice) {
                case 1 -> listEntitiesMenu();
                case 2 -> monitorMenu(a);
                case 3 -> {
                    for (Beneficiary b : org.getBeneficiaryList())
                        b.getReceivedList().reset();
                    System.out.println("All received lists reset.");
                }
                case 4 -> {
                    System.out.println("Logging out...");
                    return;
                }
                case 0 -> System.exit(0);
                default -> System.out.println("Invalid option.");
            }
        } while (true);
    }

    private void listEntitiesMenu() {
        do {
            System.out.println("\n--- Entities ---");
            System.out.println("1. Material");
            System.out.println("2. Service");
            System.out.println("0. Go Back");
            int catChoice = readInt();
            if (catChoice == 0) return;

            List<Entity> list = new ArrayList<>();
            for (Entity e : org.getEntityList()) {
                if (catChoice == 1 && e instanceof Material) list.add(e);
                if (catChoice == 2 && e instanceof Service) list.add(e);
            }

            do {
                for (int i = 0; i < list.size(); i++) {
                    RequestDonation rd = org.getCurrentDonations().get(list.get(i).getId());
                    double qty = (rd != null) ? rd.getQuantity() : 0;
                    System.out.println((i + 1) + ". " + list.get(i).getName() + " (Available: " + qty + ")");
                }
                System.out.println("0. Go Back");
                int entChoice = readInt();
                if (entChoice == 0) break;
                entChoice -= 1;

                if (entChoice < 0 || entChoice >= list.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                System.out.println(list.get(entChoice)); // εμφάνιση πλήρων πληροφοριών
            } while (true);

        } while (true);
    }

    private void monitorMenu(Admin a) {
        int choice;
        do {
            System.out.println("\n--- Monitor Organization ---");
            System.out.println("1. List Beneficiaries");
            System.out.println("2. List Donators");
            System.out.println("0. Go Back");
            choice = readInt();

            switch (choice) {
                case 1 -> listBeneficiariesMenu(a);
                case 2 -> listDonatorsMenu(a);
                case 0 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        } while (true);
    }

    private void listBeneficiariesMenu(Admin a) {
        do {
            System.out.println("\n--- Beneficiaries ---");
            List<Beneficiary> bList = org.getBeneficiaryList();

            if (bList.isEmpty()) {
                System.out.println("No beneficiaries found.");
                return;
            }

            for (int i = 0; i < bList.size(); i++)
                System.out.println((i + 1) + ". " + bList.get(i).getName());

            System.out.println("0. Go Back");
            int choice = readInt();
            if (choice == 0) return;
            choice -= 1;

            if (choice < 0 || choice >= bList.size()) {
                System.out.println("Invalid selection.");
                continue;
            }

            Beneficiary selected = bList.get(choice);
            System.out.println("\n--- " + selected.getName() + " ---");
            System.out.println("Received items:");
            selected.getReceivedList().monitor();

            System.out.println("1. Reset received list");
            System.out.println("2. Delete beneficiary");
            System.out.println("0. Back");
            int action = readInt();

            if (action == 1) {
                selected.getReceivedList().reset();
                System.out.println("Received list reset.");
            } else if (action == 2) {
                org.removeBeneficiary(selected);
                System.out.println("Beneficiary removed.");
                return;
            }

        } while (true);
    }

    private void listDonatorsMenu(Admin a) {
        do {
            System.out.println("\n--- Donators ---");
            List<Donator> dList = org.getDonatorList();

            if (dList.isEmpty()) {
                System.out.println("No donators found.");
                return;
            }

            for (int i = 0; i < dList.size(); i++)
                System.out.println((i + 1) + ". " + dList.get(i).getName());

            System.out.println("0. Go Back");
            int choice = readInt();
            if (choice == 0) return;
            choice -= 1;

            if (choice < 0 || choice >= dList.size()) {
                System.out.println("Invalid selection.");
                continue;
            }

            Donator selected = dList.get(choice);
            System.out.println("\n--- " + selected.getName() + " ---");
            System.out.println("Current offers:");
            selected.monitor();

            System.out.println("1. Delete donator");
            System.out.println("0. Back");
            int action = readInt();

            if (action == 1) {
                org.removeDonator(selected);
                System.out.println("Donator removed.");
                return;
            }

        } while (true);
    }
}