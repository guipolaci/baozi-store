package com.baozi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.model.Order;

// ACESSA A TABELA DE PEDIDOS
public interface OrderRepository extends JpaRepository<Order, Long>{

	boolean existsByClienteId(Long clienteId);
	
    boolean existsByProdutoId(Long produtoId);
}
