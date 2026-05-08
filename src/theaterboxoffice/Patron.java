package theaterboxoffice;

public class Patron {
    private String id;
    private String name;

    public Patron(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void display() {
        System.out.println("Patron ID #" + id + ": " + name);
    }
}

