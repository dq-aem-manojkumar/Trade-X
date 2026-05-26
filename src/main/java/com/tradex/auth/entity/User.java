package com.tradex.auth.entity;

import com.tradex.auth.enums.UserStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * Local application user mapped from Clerk authenticated user.
 */
@Entity
@Table(name = "users", indexes = {@Index(name = "idx_users_email", columnList = "email"), @Index(name = "idx_users_clerk_user_id", columnList = "clerk_user_id")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    /**
     * Internal database identifier.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Clerk user identifier.
     */
    @Column(name = "clerk_user_id", nullable = false, unique = true, length = 255)
    private String clerkUserId;

    /**
     * User email address.
     */
    @Column(nullable = false, unique = true, length = 255)
    private String email;

    /**
     * User first name.
     */
    @Column(name = "first_name", length = 100)
    private String firstName;

    /**
     * User last name.
     */
    @Column(name = "last_name", length = 100)
    private String lastName;

    /**
     * User phone number.
     */
    @Column(length = 20)
    private String phone;

    /**
     * Account lifecycle status.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private UserStatus status;

    /**
     * Account creation timestamp.
     * Automatically set by Hibernate.
     */
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Last modification timestamp.
     * Automatically updated by Hibernate.
     */
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /**
     * Last successful login timestamp.
     */
    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;
}