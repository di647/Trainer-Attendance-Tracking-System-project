package com.example.demo.service;

import com.example.demo.model.AttendanceLog;
import java.util.List;

public interface AttendanceLogService {
    AttendanceLog addAttendanceLog(AttendanceLog log);
    AttendanceLog updateAttendanceLog(Long id, AttendanceLog log);
    List<AttendanceLog> getAllAttendanceLogs();
}
