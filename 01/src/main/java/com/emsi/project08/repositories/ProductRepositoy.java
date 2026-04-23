package com.emsi.project08.repositories;

import com.emsi.project08.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositoy extends JpaRepository<Product, Long> {

}
