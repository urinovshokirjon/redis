package uz.urinov.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import uz.urinov.dto.ProductRequest;
import uz.urinov.entity.Product;
import uz.urinov.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    public Product create(ProductRequest request) {
        log.info("Creating new product: {}", request.getName());
        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(request.getCategory())
                .build();
        return productRepository.save(product);
    }

    public List<Product> getAll() {
        log.info(">>> Fetching all products from DATABASE");
        simulateSlowDbCall();
        return productRepository.findAll();
    }


    @Cacheable(value ="products",key = "#id")
    public Product getById(Long id) {
        log.info(">>> Fetching product with id [{}] from DATABASE", id);
        simulateSlowDbCall();
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public List<Product> getByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @CachePut(value ="products",key = "#id")
    public Product update(Long id, ProductRequest request) {
        log.info("Updating product with id [{}] from DATABASE", id);
        Product product = getById(id);
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setCategory(request.getCategory());
        return productRepository.save(product);
    }

    @CacheEvict(value ="products",key = "#id")
    public void delete(Long id) {
        log.info("Deleting product with id [{}] from DATABASE", id);
        Product product = getById(id);
        productRepository.delete(product);
    }

    private void simulateSlowDbCall() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
