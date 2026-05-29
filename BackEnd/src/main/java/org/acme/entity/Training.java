package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "trainings")
public class Training extends PanacheEntityBase {

    @Id
    public String id;

    @Column(name = "title", nullable = false)
    public String title;

    @Column(name = "description")
    public String description;

    @Column(name = "cover_url")
    public String coverUrl;

    @Column(name = "created_by", nullable = false)
    public UUID createdBy;

    @Column(name = "is_paused", nullable = false)
    public boolean isPaused = false;

    @Column(name = "created_at")
    public OffsetDateTime createdAt;

    @Column(name = "updated_at")
    public OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "training", fetch = FetchType.LAZY)
    public List<TrainingModule> modules;

    @OneToMany(mappedBy = "training", fetch = FetchType.LAZY)
    public List<LiveSession> liveSessions;

    @OneToMany(mappedBy = "training", fetch = FetchType.LAZY)
    public List<TrainingEnrollment> enrollments;

    @PrePersist
    public void prePersist() {
        if (id == null) id = UUID.randomUUID().toString();
        createdAt = OffsetDateTime.now();
        updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = OffsetDateTime.now();
    }
}
