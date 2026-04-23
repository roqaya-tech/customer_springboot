package com.emsi.project08.services;

import com.emsi.project08.entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    Product saveProduct(Product product);
    Product updateProduct(Product product);
    void deleteProduct(Long id);
    Product getProduct(Long id);
    void deleteAllProducts();
    List<Product> getAllProducts();

}
