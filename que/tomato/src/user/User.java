package user;

public class User {
    private static int idCounter=0;

    private final int id;
    private final String name;
    private final String address;
    private final String location;
    private final Cart cart;

    public User(String name, String address, String location) {
        this.id=++idCounter;
        this.name = name;
        this.address = address;
        this.location = location;
        this.cart = new Cart();
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return name;
    }

    public String getAddress(){
        return address;
    }

    public String getLocation(){
        return location;
    }

    public Cart getCart(){
        return cart;
    }
}