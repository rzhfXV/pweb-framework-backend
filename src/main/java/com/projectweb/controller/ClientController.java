package com.projectweb.controller;

import com.projectweb.dto.ApiResponse;
import com.projectweb.entity.ClientAccount;
import com.projectweb.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllClients() {
        List<ClientAccount> clients = clientService.getAllClients();
        return ResponseEntity.ok(new ApiResponse(true, "Success", clients));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerClient(@RequestBody ClientAccount client) {
        try {
            ClientAccount saved = clientService.saveClient(client);
            return ResponseEntity.ok(new ApiResponse(true, "Registrasi berhasil", saved));
        } catch (Exception e) {
            return ResponseEntity.ok(new ApiResponse(false, "Gagal registrasi: Email mungkin sudah digunakan", null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateClient(@PathVariable Integer id, @RequestBody ClientAccount client) {
        java.util.Optional<ClientAccount> existingOpt = clientService.getClientById(id);
        if (existingOpt.isPresent()) {
            ClientAccount existing = existingOpt.get();
            existing.setNamaLengkap(client.getNamaLengkap());
            existing.setEmail(client.getEmail());
            
            // Update password hanya jika ada input baru
            if (client.getPassword() != null && !client.getPassword().isEmpty()) {
                existing.setPassword(client.getPassword());
            }
            
            ClientAccount saved = clientService.saveClient(existing);
            return ResponseEntity.ok(new ApiResponse(true, "Profil berhasil diupdate", saved));
        }
        return ResponseEntity.ok(new ApiResponse(false, "Client tidak ditemukan", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteClient(@PathVariable Integer id) {
        clientService.deleteClient(id);
        return ResponseEntity.ok(new ApiResponse(true, "Client deleted", null));
    }
}
