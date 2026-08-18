package com.rlogistics.incident.dto;

/**
 * Java Record DTO dùng làm đối tượng đích cho BeanOutputConverter.
 * Record này chỉ chứa dữ liệu thô do AI bóc tách, không liên quan đến JPA.
 */
public record IncidentExtraction(
    String orderCode,
    String licensePlate,
    String incidentType,
    String urgency,
    String description,
    String reportedAt
) {}
