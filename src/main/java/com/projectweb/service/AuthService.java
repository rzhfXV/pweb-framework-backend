package com.projectweb.service;

import com.projectweb.dto.LoginRequest;
import com.projectweb.dto.LoginResponse;
import com.projectweb.entity.ClientAccount;
import com.projectweb.entity.StaffAccount;
import com.projectweb.repository.ClientAccountRepository;
import com.projectweb.repository.StaffAccountRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private StaffAccountRepository staffRepo;

    @Autowired
    private ClientAccountRepository clientRepo;

    public LoginResponse loginStaff(LoginRequest request) {
        Optional<StaffAccount> staffOpt = staffRepo.findByUsername(request.getUsername());
        if (staffOpt.isPresent()) {
            StaffAccount staff = staffOpt.get();
            if (BCrypt.checkpw(request.getPassword(), staff.getPassword())) {
                // Jangan kembalikan password
                staff.setPassword(null);
                return new LoginResponse(true, "Login berhasil", staff);
            }
        }
        return new LoginResponse(false, "Username atau password salah", null);
    }

    public LoginResponse loginClient(LoginRequest request) {
        Optional<ClientAccount> clientOpt = clientRepo.findByEmail(request.getUsername());
        if (clientOpt.isPresent()) {
            ClientAccount client = clientOpt.get();
            if (BCrypt.checkpw(request.getPassword(), client.getPassword())) {
                client.setPassword(null);
                return new LoginResponse(true, "Login berhasil", client);
            }
        }
        return new LoginResponse(false, "Email atau password salah", null);
    }
}
