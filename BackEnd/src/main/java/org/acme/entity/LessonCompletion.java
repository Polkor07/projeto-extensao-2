package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "lesson_completions")
public class LessonCompletion extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id", nullable = false)
    public TrainingLesson lesson;

    @Column(name = "user_id", nullable = false)
    public UUID userId;

    @Column(name = "completed_at")
    public OffsetDateTime completedAt;

    @PrePersist
    public void prePersist() {
        completedAt = OffsetDateTime.now();
    }
}
