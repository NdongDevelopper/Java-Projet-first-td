package com.assane.springboot.service;

import com.assane.springboot.exception.ResourceNotFoundException;
import com.assane.springboot.model.Order;
import com.assane.springboot.model.OrderDetails;
import com.assane.springboot.model.Product;
import com.assane.springboot.repository.OrderDetailsRepository;
import com.assane.springboot.repository.OrderRepository;
import com.assane.springboot.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDetailsService {

    private final OrderDetailsRepository orderDetailsRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public List<OrderDetails> findAll() {
        return orderDetailsRepository.findAll();
    }

    public OrderDetails findById(Long id) {
        return orderDetailsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ligne de commande introuvable : " + id));
    }

    public List<OrderDetails> findByOrder(Long orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new ResourceNotFoundException("Commande introuvable : " + orderId);
        }
        return orderDetailsRepository.findByOrderId(orderId);
    }

    @Transactional
    public OrderDetails create(OrderDetails details) {
        details.setId(null);
        details.setOrder(resolveOrder(details.getOrder()));
        details.setProduct(resolveProduct(details.getProduct()));
        return orderDetailsRepository.save(details);
    }

    @Transactional
    public OrderDetails update(Long id, OrderDetails data) {
        OrderDetails details = findById(id);
        details.setPrix(data.getPrix());
        details.setQuantite(data.getQuantite());
        details.setOrder(resolveOrder(data.getOrder()));
        details.setProduct(resolveProduct(data.getProduct()));
        return orderDetailsRepository.save(details);
    }

    @Transactional
    public void delete(Long id) {
        orderDetailsRepository.delete(findById(id));
    }

    private Order resolveOrder(Order order) {
        if (order == null || order.getId() == null) {
            throw new IllegalArgumentException("La commande est obligatoire : {\"order\": {\"id\": 1}}");
        }
        return orderRepository.findById(order.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Commande introuvable : " + order.getId()));
    }

    private Product resolveProduct(Product product) {
        if (product == null || product.getId() == null) {
            throw new IllegalArgumentException("Le produit est obligatoire : {\"product\": {\"id\": 1}}");
        }
        return productRepository.findById(product.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable : " + product.getId()));
    }
}
