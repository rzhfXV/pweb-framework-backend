package com.projectweb.controller;

import com.projectweb.dto.ApiResponse;
import com.projectweb.entity.StaffAccount;
import com.projectweb.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @GetMapping
    public ResponseEntity<ApiResponse> getAllStaff() {
        List<StaffAccount> staff = staffService.getAllStaff();
        return ResponseEntity.ok(new ApiResponse(true, "Success", staff));
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createStaff(@RequestBody StaffAccount staff) {
        try {
            StaffAccount saved = staffService.saveStaff(staff);
            return ResponseEntity.ok(new ApiResponse(true, "Staff created", saved));
        } catch (Exception e) {
            return ResponseEntity.ok(new ApiResponse(false, "Failed to create staff", null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateStaff(@PathVariable Integer id, @RequestBody StaffAccount staff) {
        staff.setIduser(id);
        StaffAccount saved = staffService.saveStaff(staff);
        return ResponseEntity.ok(new ApiResponse(true, "Staff updated", saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStaff(@PathVariable Integer id) {
        staffService.deleteStaff(id);
        return ResponseEntity.ok(new ApiResponse(true, "Staff deleted", null));
    }
}
