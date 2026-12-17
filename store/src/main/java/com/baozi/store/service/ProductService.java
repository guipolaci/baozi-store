package com.baozi.store.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.baozi.store.model.Product;
import com.baozi.store.repository.OrderRepository;
import com.baozi.store.repository.ProductRepository;

/**
 * Service responsavel pelas regras de negocios do produto
 * 
 * Obtém as informações do banco de dados pelo productRepository, orderRepository
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public ProductService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Product create(Product product) {
        product.setId(null); 
        return productRepository.save(product);
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public void delete(Long id) {
        Product product = findById(id); 
        if (orderRepository.existsByProdutoId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product has orders");
        }
        productRepository.delete(product);
    }
}