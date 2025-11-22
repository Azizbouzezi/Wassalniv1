package com.example.report.repository;

import com.example.report.entities.Report;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByReporterId(Long reporterId);
    List<Report> findByReportedUserId(Long reportedUserId);
    List<Report> findByStatus(Report.ReportStatus status);
    List<Report> findByRideId(Long rideId);
}

