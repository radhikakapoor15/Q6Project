package com.example.Q6.service;

import com.example.Q6.entity.Attendance;

import java.util.List;
import java.util.Optional;

public interface AttendanceService {
    public Attendance AttendanceSave(Attendance attendance);
    public List<Attendance> getAll();
    public Optional<Attendance> getById(Long id);
    public Attendance updateAttendance(Long id,Attendance attendance);
    public void deleteAttendance(Long id);

}
