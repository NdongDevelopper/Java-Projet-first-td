package com.assane.springboot.service;

import com.assane.springboot.exception.ResourceNotFoundException;
import com.assane.springboot.model.Client;
import com.assane.springboot.model.Order;
import com.assane.springboot.repository.ClientRepository;
import com.assane.springboot.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande introuvable : " + id));
    }

    public List<Order> findByClient(Long clientId) {
        if (!clientRepository.existsById(clientId)) {
            throw new ResourceNotFoundException("Client introuvable : " + clientId);
        }
        return orderRepository.findByClientId(clientId);
    }

    @Transactional
    public Order create(Order order) {
        order.setId(null);
        order.setClient(resolveClient(order.getClient()));
        return orderRepository.save(order);
    }

    @Transactional
    public Order update(Long id, Order data) {
        Order order = findById(id);
        order.setDate(data.getDate());
        order.setQuantity(data.getQuantity());
        order.setTotalPrice(data.getTotalPrice());
        order.setClient(resolveClient(data.getClient()));
        return orderRepository.save(order);
    }

    @Transactional
    public void delete(Long id) {
        orderRepository.delete(findById(id));
    }

    private Client resolveClient(Client client) {
        if (client == null || client.getId() == null) {
            throw new IllegalArgumentException("Le client est obligatoire : {\"client\": {\"id\": 1}}");
        }
        return clientRepository.findById(client.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + client.getId()));
    }
}
