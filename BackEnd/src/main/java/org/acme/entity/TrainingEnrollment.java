package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "training_enrollments")
public class TrainingEnrollment extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_id", nullable = false)
    public Training training;

    @Column(name = "user_id", nullable = false)
    public UUID userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    public TrainingClass trainingClass;

    @Column(name = "enrolled_at")
    public OffsetDateTime enrolledAt;

    @PrePersist
    public void prePersist() {
        enrolledAt = OffsetDateTime.now();
    }
}
