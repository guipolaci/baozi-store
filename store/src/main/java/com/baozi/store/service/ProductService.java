package com.baozi.store.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.baozi.store.model.Product;
import com.baozi.store.repository.OrderRepository;
import com.baozi.store.repository.ProductRepository;

// REGRAS DE NEGOCIOS DE PRODUTO
@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    // Injeção de dependência: o Spring entrega os repositories prontos
    public ProductService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Product create(Product product) {
        product.setId(null); // garante um registro novo; o banco gera o id
        return productRepository.save(product);
    }

    public Product findById(Long id) {
        // Se não encontrar, a API responde 404
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public void delete(Long id) {
        Product product = findById(id); // 404 se não existir
        // Não apaga se houver pedido ligado a este produto (409)
        if (orderRepository.existsByProdutoId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product has orders");
        }
        productRepository.delete(product);
    }
}