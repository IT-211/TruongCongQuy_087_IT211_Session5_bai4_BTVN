package com.re.ss5.service;

import com.re.ss5.entity.Product;
import com.re.ss5.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // get all
    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    // get by id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // post
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // check
    public boolean existsById(Long id) {
        return productRepository.existsById(id);
    }

    public Optional<Product> updatePartial(Long id, Map<String, Object> updates) {
        return productRepository.findById(id).map(product -> {
            // Duyệt qua từng key-value được gửi lên từ Client
            updates.forEach((key, value) -> {
                switch (key) {
                    case "name":
                        product.setName((String) value);
                        break;
                    case "price":
                        // Ép kiểu an toàn từ Number sang double để tránh lỗi lỗi cast kiểu từ JSON
                        if (value instanceof Number) {
                            product.setPrice(((Number) value).doubleValue());
                        }
                        break;
                }
            });
            return productRepository.save(product);
        });
    }

    // delete
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

}
