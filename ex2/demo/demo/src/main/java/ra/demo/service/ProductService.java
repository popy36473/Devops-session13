package ra.demo.service;

import org.hibernate.sql.Update;
import ra.demo.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getProducts();
    Product getProductById(Integer id);
    Product insertProduct(Product product);
    Product updateProduct(Integer id, Product product);
    void deleteProduct(Integer id);
    List<Product> getProductByName(String proName);
    List<Product> getProductByPrice(Double minPrice,Double maxPrice);
}
