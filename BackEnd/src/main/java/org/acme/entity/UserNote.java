package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_notes")
public class UserNote extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(name = "training_id", nullable = false)
    public String trainingId;

    @Column(name = "user_id", nullable = false)
    public UUID userId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "blocks", nullable = false, columnDefinition = "jsonb")
    public String blocks = "[]";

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
