package caterspace;

import java.util.ArrayList;

public class CaterServiceManager {

    ArrayList<CateringService> list = new ArrayList<>();

    // Add Service
    public void addService(CateringService cs) {
        list.add(cs);
        System.out.println("Service Added Successfully!");
    }

    // View All
    public void viewServices() {
        if (list.isEmpty()) {
            System.out.println("No services available.");
            return;
        }

        for (CateringService cs : list) {
            cs.display();
        }
    }

    // Search by Location
    public void searchByLocation(String location) {
        boolean found = false;

        for (CateringService cs : list) {
            if (cs.location.equalsIgnoreCase(location)) {
                cs.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No services found in this location.");
        }
    }

    // Update Service
    public void updateService(int id, String newName) {
        for (CateringService cs : list) {
            if (cs.id == id) {
                cs.name = newName;
                System.out.println("Service Updated!");
                return;
            }
        }
        System.out.println("Service not found.");
    }

    // Delete Service
    public void deleteService(int id) {
        for (CateringService cs : list) {
            if (cs.id == id) {
                list.remove(cs);
                System.out.println("Service Deleted!");
                return;
            }
        }
        System.out.println("Service not found.");
    }
}
