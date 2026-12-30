package caching;

// Real Subject
public class RealProductService implements ProductService {
    @Override
    public String getProduct(int id) {
        System.out.println("Querying database for product " + id); // slow operation
        return "Product-" + id;
    }
}
