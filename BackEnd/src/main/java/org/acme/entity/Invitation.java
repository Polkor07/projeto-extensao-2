package org.acme.entity;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "invitations")
public class Invitation extends PanacheEntityBase {

    @Id
    @GeneratedValue
    public UUID id;

    @Column(name = "email", nullable = false)
    public String email;

    @Column(name = "phone")
    public String phone;

    @Column(name = "role", nullable = false)
    public String role = "student";

    @Column(name = "invited_by", nullable = false)
    public UUID invitedBy;

    @Column(name = "status", nullable = false)
    public String status = "pending";

    @Column(name = "training_id")
    public String trainingId;

    @Column(name = "invite_token", nullable = false)
    public String inviteToken;

    @Column(name = "channel", nullable = false)
    public String channel = "email";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    public TrainingClass trainingClass;

    @Column(name = "created_at")
    public OffsetDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (inviteToken == null) inviteToken = UUID.randomUUID().toString();
        createdAt = OffsetDateTime.now();
    }
}
