package caching;

import java.util.HashMap;
import java.util.Map;

// Proxy
public class CachingProductProxy implements ProductService {
    private final ProductService realService;
    private final Map<Integer, String> cache = new HashMap<>();

    CachingProductProxy(ProductService realService) {
        this.realService = realService;
    }

    @Override
    public String getProduct(int id) {
        if (!cache.containsKey(id)) {
            cache.put(id, realService.getProduct(id));
        }
        return cache.get(id);
    }
}
