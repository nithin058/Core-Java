package caterspace;
import java.util.Scanner;

public class CaterspaceApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CaterServiceManager manager = new CaterServiceManager();

        while (true) {
            System.out.println("\n--- CaterSpace Menu ---");
            System.out.println("1. Add Service");
            System.out.println("2. View Services");
            System.out.println("3. Search by Location");
            System.out.println("4. Update Service");
            System.out.println("5. Delete Service");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();

                    System.out.print("Enter Type: ");
                    String type = sc.nextLine();

                    manager.addService(new CateringService(id, name, location, type));
                    break;

                case 2:
                    manager.viewServices();
                    break;

                case 3:
                    System.out.print("Enter location to search: ");
                    String loc = sc.nextLine();
                    manager.searchByLocation(loc);
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    manager.updateService(uid, newName);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    manager.deleteService(did);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}