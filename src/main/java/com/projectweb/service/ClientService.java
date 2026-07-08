package com.projectweb.service;

import com.projectweb.entity.ClientAccount;
import com.projectweb.repository.ClientAccountRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientAccountRepository clientRepository;

    public List<ClientAccount> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<ClientAccount> getClientById(Integer id) {
        return clientRepository.findById(id);
    }

    public ClientAccount saveClient(ClientAccount client) {
        // Jika password diubah atau klien baru, hash passwordnya
        if (client.getPassword() != null && !client.getPassword().startsWith("$2a$")) {
            String hashed = BCrypt.hashpw(client.getPassword(), BCrypt.gensalt(10));
            client.setPassword(hashed);
        }
        return clientRepository.save(client);
    }

    public void deleteClient(Integer id) {
        clientRepository.deleteById(id);
    }
}
