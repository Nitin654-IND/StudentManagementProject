package com.student.management.repository;

import com.student.management.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendenceRepository extends JpaRepository<Attendance, Long> { }
