package com.example.demo.repository;

import com.example.demo.model.DailyAttendanceSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface DailyAttendanceSummaryRepository extends JpaRepository<DailyAttendanceSummary, Long> {

    // Pagination by Employee ID
    @Query("SELECT d FROM DailyAttendanceSummary d WHERE d.employee.id = :empId")
    Page<DailyAttendanceSummary> findByEmployeeId(@Param("empId") Long empId, Pageable pageable);

    // Pagination by Employee Code + Date Range
    @Query("""
        SELECT d FROM DailyAttendanceSummary d
        WHERE d.employee.empCode = :empCode
        AND d.date BETWEEN :startDate AND :endDate
    """)
    Page<DailyAttendanceSummary> findByEmployeeCodeAndDateRange(
            @Param("empCode") String empCode,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            Pageable pageable
    );
}
