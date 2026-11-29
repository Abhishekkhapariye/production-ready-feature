package com.example.production_ready_feature.entity;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
@Setter
public class PostAuditing {

    @CreatedDate
    @Getter
    private Date CreatedDate;

    @LastModifiedDate
    @Getter
    private Date ModifiedDate;

    @CreatedBy
    private String CreatedBy;

    @LastModifiedBy
    private String ModifiedBy;










}
