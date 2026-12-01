package com.baozi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.model.Customer;

// ACESSO A TABELA DE CLIENTES
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}