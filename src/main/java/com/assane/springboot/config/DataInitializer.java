package com.assane.springboot.config;

import com.assane.springboot.model.Client;
import com.assane.springboot.model.Order;
import com.assane.springboot.model.OrderDetails;
import com.assane.springboot.model.Product;
import com.assane.springboot.repository.ClientRepository;
import com.assane.springboot.repository.OrderDetailsRepository;
import com.assane.springboot.repository.OrderRepository;
import com.assane.springboot.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Insere quelques donnees de test au premier demarrage (si la base est vide).
 * Supprimez cette classe si vous n'en voulez pas.
 */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailsRepository;

    @Override
    public void run(String... args) {
        if (clientRepository.count() > 0) {
            return;
        }

        Client awa = clientRepository.save(new Client(null, "Awa", "Diop", "awa.diop@example.com", new ArrayList<>()));
        clientRepository.save(new Client(null, "Moussa", "Fall", "moussa.fall@example.com", new ArrayList<>()));

        Product clavier = productRepository.save(new Product(null, "Clavier", 15000, new ArrayList<>()));
        Product souris = productRepository.save(new Product(null, "Souris", 8000, new ArrayList<>()));
        productRepository.save(new Product(null, "Ecran 24 pouces", 95000, new ArrayList<>()));

        Order order = orderRepository.save(new Order(null, LocalDate.now(), 3, 31000, awa, new ArrayList<>()));
        orderDetailsRepository.save(new OrderDetails(null, 15000, 1, order, clavier));
        orderDetailsRepository.save(new OrderDetails(null, 8000, 2, order, souris));
    }
}
