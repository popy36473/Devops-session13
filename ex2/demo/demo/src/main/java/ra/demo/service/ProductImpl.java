package ra.demo.service;

import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.demo.model.entity.Product;
import ra.demo.repository.ProductRepository;

import java.util.List;
@Service
public class ProductImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Integer id) {
        Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("không tồn tại sản phẩm có mã "+id));
        return product;
    }

    @Override
    public Product insertProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Integer id, Product product) {
        productRepository.findById(id).orElseThrow(()->new RuntimeException("không tồn tại sản phẩm có mã "+id));
        product.setProId(id);
        return productRepository.save(product);
    }


    @Override
    public void deleteProduct(Integer id) {
        productRepository.findById(id).orElseThrow(()->new RuntimeException("không tồn tại sản phẩm có mã "+id));
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> getProductByName(String proName) {

        return productRepository.findAllByProNameContaining(proName);
    }

    @Override
    public List<Product> getProductByPrice(Double minPrice, Double maxPrice) {

        return productRepository.findAllByPriceBetween(minPrice,maxPrice);
    }
}
