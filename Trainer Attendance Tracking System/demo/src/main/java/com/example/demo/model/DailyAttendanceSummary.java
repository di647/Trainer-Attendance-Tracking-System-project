// package com.example.demo.model;

// public class DailyAttendanceSummary {
    
// }


// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.EnumType;
// import jakarta.persistence.Enumerated;
// import java.time.LocalDate;

// @Entity
// public class DailyAttendanceSummary {

//     @Id
//     private Long summaryld;

//     @ManyToOne
//     private Employee employee;

//     private LocalDate date;

//     @Enumerated(EnumType.STRING)
//     private AttendanceLogStatus status;

//     public DailyAttendanceSummary() {
//         // Required by JPA for entity instantiation via reflection
//     }

//     public Long getSummaryld() {
//         return summaryld;
//     }

//     public void setSummaryld(Long summaryld) {
//         this.summaryld = summaryld;
//     }

//     public Employee getEmployee() {
//         return employee;
//     }

//     public void setEmployee(Employee employee) {
//         this.employee = employee;
//     }

//     public LocalDate getDate() {
//         return date;
//     }
    
//     public void setDate(LocalDate date) {
//         this.date = date;
//     }

//     public AttendanceLogStatus getStatus() {
//         return status;
//     }

//     public void setStatus(AttendanceLogStatus status) {
//         this.status = status;
//     }
// }

// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.EnumType;
// import jakarta.persistence.Enumerated;
// import java.time.LocalDate;

// @Entity
// public class DailyAttendanceSummary {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long summaryld;

//     @ManyToOne
//     private Employee employee;

//     private LocalDate date;

//     @Enumerated(EnumType.STRING)
//     private AttendanceLogStatus status;

//     public DailyAttendanceSummary() {
//         // Required by JPA for entity instantiation via reflection
//     }

//     public Long getSummaryld() {
//         return summaryld;
//     }

//     public void setSummaryld(Long summaryld) {
//         this.summaryld = summaryld;
//     }

//     public Employee getEmployee() {
//         return employee;
//     }

//     public void setEmployee(Employee employee) {
//         this.employee = employee;
//     }

//     public LocalDate getDate() {
//         return date;
//     }
    
//     public void setDate(LocalDate date) {
//         this.date = date;
//     }

//     public AttendanceLogStatus getStatus() {
//         return status;
//     }

//     public void setStatus(AttendanceLogStatus status) {
//         this.status = status;
//     }
// }


package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Transient;
import java.time.LocalDate;

@Entity
public class DailyAttendanceSummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long summaryld;

    @ManyToOne
    private Employee employee;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private AttendanceLogStatus status;

    // Transient field to receive employeeCode from client (NOT stored in DB)
    @Transient
    private String employeeCode;

    public DailyAttendanceSummary() {
        // Required by JPA for entity instantiation via reflection
    }

    public Long getSummaryld() {
        return summaryld;
    }

    public void setSummaryld(Long summaryld) {
        this.summaryld = summaryld;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public AttendanceLogStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceLogStatus status) {
        this.status = status;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }
}