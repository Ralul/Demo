package com.example.demo.mapper;

import com.example.demo.jpa.AuditJpa;
import com.example.demo.model.Audit;

public class AuditJpaMapper {
    public AuditJpa toPersistence(Audit audit){
        return audit == null ? null : new AuditJpa(audit);
    }
    public Audit fromPersistence(AuditJpa audit) {
        return audit == null ? new Audit(null, null) : new Audit(audit);
    }
}
