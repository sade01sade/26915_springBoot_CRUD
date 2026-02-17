package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // CREATE 
    public String addNewProduct(Product product) {

        if (productRepository.existsById(product.getId())) {
            return "Product ID already exists";
        }

        if (productRepository.existsByName(product.getName())) {
            return "Product name already exists";
        }

        productRepository.save(product);
        return "Product added successfully";
    }

    //  READ ALL 
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    //  READ BY ID 
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // ================= UPDATE =================
    public String updateProduct(Long id, Product updatedProduct) {

        Optional<Product> existingProduct = productRepository.findById(id);

        if (existingProduct.isEmpty()) {
            return "Product not found";
        }

        Product product = existingProduct.get();

        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setCategory(updatedProduct.getCategory());
        product.setStockQuantity(updatedProduct.getStockQuantity());
        product.setBrand(updatedProduct.getBrand());

        productRepository.save(product);

        return "Product updated successfully";
    }

    // ================= DELETE =================
    public String deleteProduct(Long id) {

        if (!productRepository.existsById(id)) {
            return "Product not found";
        }

        productRepository.deleteById(id);
        return "Product deleted successfully";
    }
}
