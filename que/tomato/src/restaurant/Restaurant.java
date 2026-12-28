package restaurant;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Restaurant {
    private static int idCounter = 0;

    private final int id;
    private String name;
    private String location;
    private String address;
    private List<MenuItem> menuItems;

    public Restaurant(String name, String location, String address) {
        this.id = ++idCounter;
        this.name = name;
        this.location = location;
        this.address = address;
        this.menuItems = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getLocation() {
        return location;
    }

    public List<MenuItem> getMenuItems() {
        return Collections.unmodifiableList(menuItems);
    }

    public void addMenuItem(MenuItem menuItem) {
        menuItems.add(menuItem);
    }

    public void removeMenuItem(MenuItem menuItem) {
        menuItems.remove(menuItem);
    }
}
