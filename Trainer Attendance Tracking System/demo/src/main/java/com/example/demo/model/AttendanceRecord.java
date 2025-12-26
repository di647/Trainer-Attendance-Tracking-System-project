// package com.example.demo.model;

// public class AttendanceRecord {
    
// }
package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.time.LocalDate;

@Entity
public class AttendanceRecord {

    @Id
    private Long attendanceRecordid;

    @ManyToOne
    private Employee employee;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private AttendanceLogStatus status;

    public AttendanceRecord() {
        // Required by JPA for entity instantiation via reflection
    }

    public Long getAttendanceRecordid() {
        return attendanceRecordid;
    }

    public void setAttendanceRecordid(Long attendanceRecordid) {
        this.attendanceRecordid = attendanceRecordid;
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
}

