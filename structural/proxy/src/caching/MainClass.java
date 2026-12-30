package caching;

// Client
public class MainClass {
    public static void main(String[] args) {
        ProductService service = new CachingProductProxy(new RealProductService());
        System.out.println(service.getProduct(1)); // from the database
        System.out.println(service.getProduct(1)); // from the cache
    }
}
