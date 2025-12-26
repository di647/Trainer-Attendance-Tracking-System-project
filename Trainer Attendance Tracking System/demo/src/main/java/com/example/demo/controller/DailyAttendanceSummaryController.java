// package com.examly.springapp.controller;

// import com.examly.springapp.model.DailyAttendanceSummary;
// import com.examly.springapp.service.DailyAttendanceSummaryService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;
// import org.springframework.format.annotation.DateTimeFormat;
// import org.springframework.web.bind.annotation.*;

// import java.time.LocalDate;

// @RestController
// @RequestMapping("/daily-summary")
// public class DailyAttendanceSummaryController {

//     @Autowired
//     private DailyAttendanceSummaryService service;

//     // Pagination by Employee ID
//     @GetMapping("/employee/{id}")
//     public Page<DailyAttendanceSummary> getByEmployeeId(
//             @PathVariable Long id,
//             Pageable pageable) {
//         return service.getByEmployeeId(id, pageable);
//     }

//     // Pagination by Employee Code + Date Range
//     @GetMapping("/employee/code/{empCode}")
//     public Page<DailyAttendanceSummary> getByEmployeeCode(
//             @PathVariable String empCode,
//             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
//             @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
//             Pageable pageable) {
//         return service.getByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);
//     }

//     // Create Daily Summary (Day 6 PostMapping)
//     @PostMapping("/create")
//     public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
//         return service.saveSummary(summary);
//     }
// }


package com.example.demo.controller;

import com.example.demo.model.DailyAttendanceSummary;
import com.example.demo.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService service;

    @GetMapping("/employee/{id}")
    public Page<DailyAttendanceSummary> getByEmployeeId(
            @PathVariable Long id,
            Pageable pageable) {
        return service.getByEmployeeId(id, pageable);
    }

    @GetMapping("/employee/code/{empCode}")
    public Page<DailyAttendanceSummary> getByEmployeeCode(
            @PathVariable String empCode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Pageable pageable) {
        return service.getByEmployeeCodeAndDateRange(empCode, startDate, endDate, pageable);
    }

    @PostMapping("/create")
    public DailyAttendanceSummary createSummary(@RequestBody DailyAttendanceSummary summary) {
        return service.saveSummary(summary);
    }
}
