package com.rlogistics.incident.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * JPA Entity đại diện cho bản ghi sự cố trong cơ sở dữ liệu.
 * Entity này được tách biệt hoàn toàn khỏi lớp DTO bóc tách từ AI
 * để đảm bảo nguyên tắc Lập trình Phòng thủ (Defensive Programming).
 */
@Entity
@Table(name = "incident_reports")
public class IncidentReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String orderCode;

    @Column(nullable = false)
    private String licensePlate;

    private String incidentType;

    private String urgency;

    @Column(length = 2000)
    private String description;

    private String reportedAt;

    private LocalDateTime createdAt;

    // Constructor mặc định bắt buộc cho Hibernate/JPA
    public IncidentReport() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderCode() { return orderCode; }
    public void setOrderCode(String orderCode) { this.orderCode = orderCode; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public String getIncidentType() { return incidentType; }
    public void setIncidentType(String incidentType) { this.incidentType = incidentType; }

    public String getUrgency() { return urgency; }
    public void setUrgency(String urgency) { this.urgency = urgency; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getReportedAt() { return reportedAt; }
    public void setReportedAt(String reportedAt) { this.reportedAt = reportedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}
