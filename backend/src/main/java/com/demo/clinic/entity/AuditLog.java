package com.demo.clinic.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class AuditLog extends BaseEntity {
    @Column(nullable = false)
    private String actor;
    @Column(nullable = false)
    private String action;
    private String entityType;
    private String entityId;

    public String getActor() { return actor; }
    public void setActor(String actor) { this.actor = actor; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }
    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }
}
