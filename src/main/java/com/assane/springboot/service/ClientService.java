package com.assane.springboot.service;

import com.assane.springboot.exception.ResourceNotFoundException;
import com.assane.springboot.model.Client;
import com.assane.springboot.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable : " + id));
    }

    @Transactional
    public Client create(Client client) {
        client.setId(null);
        return clientRepository.save(client);
    }

    @Transactional
    public Client update(Long id, Client data) {
        Client client = findById(id);
        client.setFirstname(data.getFirstname());
        client.setLastname(data.getLastname());
        client.setEmail(data.getEmail());
        return clientRepository.save(client);
    }

    @Transactional
    public void delete(Long id) {
        clientRepository.delete(findById(id));
    }
}
