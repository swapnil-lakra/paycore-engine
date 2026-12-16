package com.paycore.domain;

import java.time.Instant;

public class AuditableEntity {
    private final String id;
    private final Instant createdAt;

    protected AuditableEntity(String id, Instant createdAt){
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("Entity id must not be null or blank");
        }

        this.id = id;
        this.createdAt = createdAt != null ? createdAt : Instant.now();
    }

    public String getId(){
        return id;
    }

    public Instant getCreatedAt(){
        return createdAt;
    }
}
