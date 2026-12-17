package com.baozi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.model.Customer;

/**
 * Interface CustomerRepository para receber as informações dos clientes diretamente do banco de dados
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}