package caterspace;

public class CateringService {
    int id;
    String name;
    String location;
    String type;

    public CateringService(int id, String name, String location, String type) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.type = type;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Type: " + type);
        System.out.println("------------------------");
    }
}