// package com.example.demo.controller;

// public class AttendanceLogController {
    
// }


package com.example.demo.controller;

import com.example.demo.model.AttendanceLog;
import com.example.demo.service.AttendanceLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    private final AttendanceLogService service;

    public AttendanceLogController(AttendanceLogService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    public AttendanceLog addAttendanceLog(@RequestBody AttendanceLog log) {
        return service.addAttendanceLog(log);
    }

    @PutMapping("/{id}")
    public AttendanceLog updateAttendanceLog(@PathVariable Long id, @RequestBody AttendanceLog log) {
        return service.updateAttendanceLog(id, log);
    }

    @GetMapping
    public List<AttendanceLog> getAllAttendanceLogs() {
        return service.getAllAttendanceLogs();
    }
}
