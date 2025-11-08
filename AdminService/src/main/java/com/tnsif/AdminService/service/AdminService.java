package com.tnsif.AdminService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.AdminService.Admin;
import com.tnsif.AdminService.AdminNotFoundException;
import com.tnsif.AdminService.repository.AdminRepository;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin createAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Admin getAdminById(Integer id) {
        return adminRepository.findById(id)
                .orElseThrow(() -> new AdminNotFoundException("Admin not found with id: " + id));
    }

    public Admin updateAdmin(Integer id, Admin updatedAdmin) {
        Admin existing = getAdminById(id);

        existing.setName(updatedAdmin.getName());
        existing.setEmail(updatedAdmin.getEmail());
        existing.setPhoneNumber(updatedAdmin.getPhoneNumber());
        existing.setUsername(updatedAdmin.getUsername());
        existing.setPassword(updatedAdmin.getPassword());
        existing.setRole(updatedAdmin.getRole());
        existing.setAddress(updatedAdmin.getAddress());

        return adminRepository.save(existing);
    }


    public void deleteAdmin(Integer id) {
        Admin existing = getAdminById(id);
        adminRepository.delete(existing);
    }
}
