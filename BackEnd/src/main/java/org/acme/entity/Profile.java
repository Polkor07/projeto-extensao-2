package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;
 
@Entity
@Table(name = "profiles")
public class Profile extends PanacheEntityBase {
 
    @Id
    @GeneratedValue
    public UUID id;
 
    @Column(name = "user_id", nullable = false, unique = true)
    public UUID userId;
 
    @Column(name = "username")
    public String username;
 
    @Column(name = "last_name")
    public String lastName;
 
    @Column(name = "avatar_url")
    public String avatarUrl;
 
    @Column(name = "enrollment_status", nullable = false)
    public String enrollmentStatus = "active";
 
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
 
