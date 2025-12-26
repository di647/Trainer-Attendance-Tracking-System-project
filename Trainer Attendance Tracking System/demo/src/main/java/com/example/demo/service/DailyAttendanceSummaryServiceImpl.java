// package com.examly.springapp.service;

// import com.examly.springapp.model.DailyAttendanceSummary;
// import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;

// import java.time.LocalDate;

// @Service
// public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

//     @Autowired
//     private DailyAttendanceSummaryRepository repository;

//     @Override
//     public Page<DailyAttendanceSummary> getByEmployeeId(Long id, Pageable pageable) {
//         return repository.findByEmployeeId(id, pageable);
//     }

//     @Override
//     public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
//             String empCode, LocalDate startDate, LocalDate endDate, Pageable pageable) {
//         return repository.findByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);
//     }
// }


// package com.examly.springapp.service;

// import com.examly.springapp.model.DailyAttendanceSummary;
// import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;

// import java.time.LocalDate;

// @Service
// public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

//     @Autowired
//     private DailyAttendanceSummaryRepository repository;

//     @Override
//     public Page<DailyAttendanceSummary> getByEmployeeId(Long id, Pageable pageable) {
//         return repository.findByEmployeeId(id, pageable);
//     }

//     @Override
//     public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
//             String empCode,
//             LocalDate startDate,
//             LocalDate endDate,
//             Pageable pageable) {
//         return repository.findByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);
//     }

//     @Override
//     public DailyAttendanceSummary saveSummary(DailyAttendanceSummary summary) {
//         return repository.save(summary);
//     }
// }


// package com.examly.springapp.service;

// import com.examly.springapp.model.DailyAttendanceSummary;
// import com.examly.springapp.model.Employee;
// import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
// import com.examly.springapp.repository.EmployeeRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.stereotype.Service;

// import java.time.LocalDate;

// @Service
// public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

//     @Autowired
//     private DailyAttendanceSummaryRepository repository;

//     @Autowired
//     private EmployeeRepository employeeRepository;

//     @Override
//     public Page<DailyAttendanceSummary> getByEmployeeId(Long id, Pageable pageable) {
//         return repository.findByEmployeeId(id, pageable);
//     }

//     @Override
//     public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
//             String empCode,
//             LocalDate startDate,
//             LocalDate endDate,
//             Pageable pageable) {
//         return repository.findByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);
//     }

//     @Override
//     public DailyAttendanceSummary saveSummary(DailyAttendanceSummary summary) {
//         // Find employee by empCode and set it
//         if (summary.getEmployee() == null && summary.getEmployee().getId() == null) {
//             // Try to find employee by code from the request (if empCode was sent)
//             // This assumes you might send employeeCode in the request
//             // For now, we just save as-is, but ensure employee is set
//         }
//         return repository.save(summary);
//     }
// }

package com.example.demo.service;

import com.example.demo.model.DailyAttendanceSummary;
import com.example.demo.model.Employee;
import com.example.demo.repository.DailyAttendanceSummaryRepository;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class DailyAttendanceSummaryServiceImpl implements DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Page<DailyAttendanceSummary> getByEmployeeId(Long id, Pageable pageable) {
        return repository.findByEmployeeId(id, pageable);
    }

    @Override
    public Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
            String empCode,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable) {
        return repository.findByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);
    }

    @Override
    public DailyAttendanceSummary saveSummary(DailyAttendanceSummary summary) {
        // If employee is null but employeeCode is provided, find the employee
        if (summary.getEmployee() == null && summary.getEmployeeCode() != null) {
            Optional<Employee> employee = employeeRepository.findByEmpCode(summary.getEmployeeCode());
            if (employee.isPresent()) {
                summary.setEmployee(employee.get());
            } else {
                throw new RuntimeException("Employee with code " + summary.getEmployeeCode() + " not found");
            }
        }
        
        // If employee is still null after all checks, throw error
        if (summary.getEmployee() == null) {
            throw new RuntimeException("Employee must be set or employeeCode must be provided");
        }
        
        return repository.save(summary);
    }
}