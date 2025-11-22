package com.example.report.service;

import com.example.report.dto.CreateReportRequest;
import com.example.report.entities.Report;

import java.util.List;

public interface ReportService {
    Report createReport(CreateReportRequest request);
    List<Report> getAllReports();
    List<Report> getReportsByStatus(Report.ReportStatus status);
    List<Report> getReportsByReporter(Long reporterId);
    List<Report> getReportsByReportedUser(Long reportedUserId);
    Report updateReportStatus(Long reportId, Report.ReportStatus status);
    Report getReportById(Long reportId);
}

