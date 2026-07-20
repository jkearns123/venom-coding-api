package com.venomcoding.venom_coding_api.accessrequest.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "access_request")
public class AccessRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 150)
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 254)
    @Column(name = "email", nullable = false, length = 254)
    private String email;

    @NotBlank
    @Size(max = 150)
    @Column(name = "organisation", nullable = false, length = 150)
    private String organisation;

    @NotBlank
    @Size(max = 50)
    @Column(name = "intended_use", nullable = false, length = 50)
    private String intendedUse;

    @NotBlank
    @Size(max = 50)
    @Column(name = "access_type", nullable = false, length = 50)
    private String accessType;

    @NotBlank
    @Size(max = 300)
    @Column(name = "reason", nullable = false, length = 300)
    private String reason;

    @Column(name = "access_start_date", nullable = false)
    private LocalDate accessStartDate;

    @Column(name = "access_end_date")
    private LocalDate accessEndDate;

    @Column(name = "confirmed", nullable = false)
    private boolean confirmed;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AccessRequestStatus status;

    /**
     * Link back to the User via their public UUID (user.publicId).
     * DB column type: uuid (Postgres) or varchar(36), depending on your schema.
     */
    @Column(name = "user_public_id")
    private UUID userPublicId;

    /**
     * Optional supporting document (PDF / JPG / PNG) stored in a separate table.
     */
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "document_id")
    private AccessRequestDocument supportingDocument;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = AccessRequestStatus.PENDING;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOrganisation() {
        return organisation;
    }

    public void setOrganisation(String organisation) {
        this.organisation = organisation;
    }

    public String getIntendedUse() {
        return intendedUse;
    }

    public void setIntendedUse(String intendedUse) {
        this.intendedUse = intendedUse;
    }

    public String getAccessType() {
        return accessType;
    }

    public void setAccessType(String accessType) {
        this.accessType = accessType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getAccessStartDate() {
        return accessStartDate;
    }

    public void setAccessStartDate(LocalDate accessStartDate) {
        this.accessStartDate = accessStartDate;
    }

    public LocalDate getAccessEndDate() {
        return accessEndDate;
    }

    public void setAccessEndDate(LocalDate accessEndDate) {
        this.accessEndDate = accessEndDate;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public AccessRequestStatus getStatus() {
        return status;
    }

    public void setStatus(AccessRequestStatus status) {
        this.status = status;
    }

    public UUID getUserPublicId() {
        return userPublicId;
    }

    public void setUserPublicId(UUID userPublicId) {
        this.userPublicId = userPublicId;
    }

    public AccessRequestDocument getSupportingDocument() {
        return supportingDocument;
    }

    public void setSupportingDocument(AccessRequestDocument supportingDocument) {
        this.supportingDocument = supportingDocument;
    }
}
