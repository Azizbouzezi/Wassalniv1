package com.example.report.dto;

import com.example.report.entities.Report;
import lombok.Data;

@Data
public class CreateReportRequest {
    private Long reporterId;
    private Long reportedUserId;
    private Long rideId;
    private Report.ReportReason reason;
    private String description;
}

