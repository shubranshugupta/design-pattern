package restaurant;

public class MenuItem {
    private static int idCounter = 0;
    private final int id;
    private final String name;
    private int price;

    public MenuItem(String name, int price) {
        this.id = ++idCounter;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}
