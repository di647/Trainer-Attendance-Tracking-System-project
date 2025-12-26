// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;

// @Entity
// public class AdminUser {

//     @Id
//     private Long adminId;

//     public AdminUser() {}

//     public Long getAdminId() {
//         return adminId;
//     }

//     public void setAdminId(Long adminId) {
//         this.adminId = adminId;
//     }
// }


// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;

// @Entity
// public class AdminUser {

//     @Id
//     private Long adminId;

//     public AdminUser() {
//     }

//     public Long getAdminId() {
//         return adminId;
//     }

//     public void setAdminId(Long adminId) {
//         this.adminId = adminId;
//     }
// }


package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class AdminUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long adminId;

    private String username;
    private String password;

    public AdminUser() {
    }

    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}