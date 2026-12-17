package com.baozi.store.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.baozi.store.model.Order;
import com.baozi.store.repository.CustomerRepository;
import com.baozi.store.repository.OrderRepository;
import com.baozi.store.repository.ProductRepository;

/**
 * Service responsavel pelas regras de negocios dos pedidos
 * 
 * Obtém as informações do banco de dados pelo customerRepository, orderRepository, productRepository
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public Order create(Order order) {

        if (order.getClienteId() == null || order.getProdutoId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "clienteId and produtoId are required");
        }
        if (order.getQuantidade() == null || order.getQuantidade() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "quantidade must be greater than zero");
        }

        if (!customerRepository.existsById(order.getClienteId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }
        if (!productRepository.existsById(order.getProdutoId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }
        order.setId(null);
        return orderRepository.save(order);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public void delete(Long id) {
        Order order = findById(id);
        orderRepository.delete(order);
    }
}