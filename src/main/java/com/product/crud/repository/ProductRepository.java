package com.product.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.crud.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
