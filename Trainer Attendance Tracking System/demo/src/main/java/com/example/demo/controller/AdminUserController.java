// package com.examly.springapp.controller;

// import com.examly.springapp.model.AdminUser;
// import com.examly.springapp.service.AdminUserService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/admin")
// public class AdminUserController {

//     @Autowired
//     private AdminUserService service;

//     @PostMapping("/create")
//     public AdminUser createAdmin(@RequestBody AdminUser adminUser) {
//         return service.saveAdmin(adminUser);
//     }

//     @GetMapping("/{id}")
//     public AdminUser getAdminById(@PathVariable Long id) {
//         return service.getAdminById(id);
//     }

//     @PutMapping("/{id}")
//     public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser adminUser) {
//         return service.updateAdmin(id, adminUser);
//     }

//     @GetMapping
//     public List<AdminUser> getAllAdmins() {
//         return service.getAllAdmins();
//     }
// }


package com.example.demo.controller;

import com.example.demo.model.AdminUser;
import com.example.demo.service.AdminUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private AdminUserService service;

    @PostMapping("/create")
    public AdminUser createAdmin(@RequestBody AdminUser adminUser) {
        return service.saveAdmin(adminUser);
    }

    @GetMapping("/{id}")
    public AdminUser getAdminById(@PathVariable Long id) {
        return service.getAdminById(id);
    }

    @PutMapping("/{id}")
    public AdminUser updateAdmin(@PathVariable Long id, @RequestBody AdminUser adminUser) {
        return service.updateAdmin(id, adminUser);
    }

    @GetMapping
    public List<AdminUser> getAllAdmins() {
        return service.getAllAdmins();
    }
}
