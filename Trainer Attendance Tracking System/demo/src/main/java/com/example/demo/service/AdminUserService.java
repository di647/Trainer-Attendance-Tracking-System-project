// package com.examly.springapp.service;

// import com.examly.springapp.model.AdminUser;

// import java.util.List;

// public interface AdminUserService {
//     AdminUser saveAdmin(AdminUser adminUser);
//     AdminUser getAdminById(Long id);
//     AdminUser updateAdmin(Long id, AdminUser adminUser);
//     List<AdminUser> getAllAdmins();
// }


package com.example.demo.service;

import com.example.demo.model.AdminUser;

import java.util.List;

public interface AdminUserService {

    AdminUser saveAdmin(AdminUser adminUser);

    AdminUser getAdminById(Long id);

    AdminUser updateAdmin(Long id, AdminUser adminUser);

    List<AdminUser> getAllAdmins();
}
