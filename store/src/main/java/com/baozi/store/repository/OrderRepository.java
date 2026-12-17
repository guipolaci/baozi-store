package com.baozi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozi.store.model.Order;

/**
 * Interface OrderRepository para receber as informações dos pedidos diretamente do banco de dados
 */
public interface OrderRepository extends JpaRepository<Order, Long>{

	boolean existsByClienteId(Long clienteId);
	
    boolean existsByProdutoId(Long produtoId);
}
