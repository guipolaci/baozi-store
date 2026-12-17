package com.baozi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.model.Product;

/**
 * Interface ProductRepository para receber as informações dos produtos diretamente do banco de dados
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}