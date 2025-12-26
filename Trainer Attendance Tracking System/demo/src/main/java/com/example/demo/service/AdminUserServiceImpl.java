// package com.examly.springapp.service;

// import com.examly.springapp.model.AdminUser;
// import com.examly.springapp.repository.AdminUserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;
// import java.util.Optional;

// @Service
// public class AdminUserServiceImpl implements AdminUserService {

//     @Autowired
//     private AdminUserRepository repository;

//     @Override
//     public AdminUser saveAdmin(AdminUser adminUser) {
//         return repository.save(adminUser);
//     }

//     @Override
//     public AdminUser getAdminById(Long id) {
//         return repository.findById(id).orElseThrow(() -> new RuntimeException("Admin not found"));
//     }

//     @Override
//     public AdminUser updateAdmin(Long id, AdminUser adminUser) {
//         AdminUser existing = getAdminById(id);
//         existing.setAdminId(adminUser.getAdminId());
//         return repository.save(existing);
//     }

//     @Override
//     public List<AdminUser> getAllAdmins() {
//         return repository.findAll();
//     }
// }



// package com.examly.springapp.service;

// import com.examly.springapp.model.AdminUser;
// import com.examly.springapp.repository.AdminUserRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class AdminUserServiceImpl implements AdminUserService {

//     @Autowired
//     private AdminUserRepository repository;

//     @Override
//     public AdminUser saveAdmin(AdminUser adminUser) {
//         return repository.save(adminUser);
//     }

//     @Override
//     public AdminUser getAdminById(Long id) {
//         return repository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Admin not found"));
//     }

//     @Override
//     public AdminUser updateAdmin(Long id, AdminUser adminUser) {
//         AdminUser existing = getAdminById(id);
//         return repository.save(existing); // DO NOT modify ID
//     }

//     @Override
//     public List<AdminUser> getAllAdmins() {
//         return repository.findAll();
//     }
// }

package com.example.demo.service;

import com.example.demo.model.AdminUser;
import com.example.demo.repository.AdminUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private AdminUserRepository repository;

    @Override
    public AdminUser saveAdmin(AdminUser adminUser) {
        return repository.save(adminUser);
    }

    @Override
    public AdminUser getAdminById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }

    @Override
    public AdminUser updateAdmin(Long id, AdminUser adminUser) {
        AdminUser existing = getAdminById(id);
        existing.setUsername(adminUser.getUsername());
        existing.setPassword(adminUser.getPassword());
        return repository.save(existing);
    }

    @Override
    public List<AdminUser> getAllAdmins() {
        return repository.findAll();
    }
}