package com.mini.project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name="audit_logs")
@Data
public class AuditLog {
    @Id
    @GeneratedValue
    private Long id;
    private String action;
    private String performedBy;
    private LocalDateTime timestamp;
    private String details;
}

