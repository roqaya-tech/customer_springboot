package com.emsi.project08.services;

import com.emsi.project08.entities.Product;
import com.emsi.project08.repositories.ProductRepositoy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductServiceImp implements ProductService {
    @Autowired
    ProductRepositoy productRepositoy;

    @Override
    public Product saveProduct(Product product) {
        return productRepositoy.save(product);
    }

    @Override
    public Product updateProduct(Product product) {
        return productRepositoy.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepositoy.deleteById(id);
    }

    @Override
    public Product getProduct(Long id) {
        return productRepositoy.findById(id).get();
    }

    @Override
    public void deleteAllProducts() {
        productRepositoy.deleteAll();
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepositoy.findAll();
    }
}
