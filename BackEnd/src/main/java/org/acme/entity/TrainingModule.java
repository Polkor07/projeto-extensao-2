package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "training_modules")
public class TrainingModule extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_id", nullable = false)
    public Training training;

    @Column(name = "title", nullable = false)
    public String title;

    @Column(name = "position", nullable = false)
    public int position = 0;

    @Column(name = "created_at")
    public OffsetDateTime createdAt;

    @OneToMany(mappedBy = "module", fetch = FetchType.LAZY)
    public List<TrainingLesson> lessons;

    @PrePersist
    public void prePersist() {
        createdAt = OffsetDateTime.now();
    }
}
