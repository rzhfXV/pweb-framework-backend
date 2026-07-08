package com.projectweb.service;

import com.projectweb.entity.StaffAccount;
import com.projectweb.repository.StaffAccountRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffAccountRepository staffRepository;

    public List<StaffAccount> getAllStaff() {
        return staffRepository.findAll();
    }

    public Optional<StaffAccount> getStaffById(Integer id) {
        return staffRepository.findById(id);
    }

    public StaffAccount saveStaff(StaffAccount staff) {
        if (staff.getPassword() != null && !staff.getPassword().startsWith("$2a$")) {
            String hashed = BCrypt.hashpw(staff.getPassword(), BCrypt.gensalt(10));
            staff.setPassword(hashed);
        }
        return staffRepository.save(staff);
    }

    public void deleteStaff(Integer id) {
        staffRepository.deleteById(id);
    }
}
