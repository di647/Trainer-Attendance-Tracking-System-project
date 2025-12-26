// package com.examly.springapp.service;

// import com.examly.springapp.model.DailyAttendanceSummary;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.Pageable;

// import java.time.LocalDate;

// public interface DailyAttendanceSummaryService {

//     Page<DailyAttendanceSummary> getByEmployeeId(Long id, Pageable pageable);

//     Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
//             String empCode,
//             LocalDate startDate,
//             LocalDate endDate,
//             Pageable pageable
//     );

//     DailyAttendanceSummary saveSummary(DailyAttendanceSummary summary);
// }


package com.example.demo.service;

import com.example.demo.model.DailyAttendanceSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface DailyAttendanceSummaryService {

    Page<DailyAttendanceSummary> getByEmployeeId(Long id, Pageable pageable);

    Page<DailyAttendanceSummary> getByEmployeeCodeAndDateRange(
            String empCode,
            LocalDate startDate,
            LocalDate endDate,
            Pageable pageable
    );

    DailyAttendanceSummary saveSummary(DailyAttendanceSummary summary);
}
