package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "live_sessions")
public class LiveSession extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_id", nullable = false)
    public Training training;

    @Column(name = "title", nullable = false)
    public String title;

    @Column(name = "meeting_url")
    public String meetingUrl;

    @Column(name = "scheduled_at")
    public OffsetDateTime scheduledAt;

    @Column(name = "is_active", nullable = false)
    public boolean isActive = false;

    @Column(name = "created_at")
    public OffsetDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = OffsetDateTime.now();
    }
}
