package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "space_posts")
public class SpacePost extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(name = "training_id", nullable = false)
    public String trainingId;

    @Column(name = "user_id", nullable = false)
    public UUID userId;

    @Column(name = "content", nullable = false)
    public String content;

    @Column(name = "created_at")
    public OffsetDateTime createdAt;

    @Column(name = "updated_at")
    public OffsetDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = OffsetDateTime.now();
        updatedAt = OffsetDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = OffsetDateTime.now();
    }
}
