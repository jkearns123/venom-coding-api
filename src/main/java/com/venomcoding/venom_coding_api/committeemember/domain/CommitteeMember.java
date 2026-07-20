package com.venomcoding.venom_coding_api.committeemember.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "committee_member")
public class CommitteeMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @UuidGenerator
    @Column(name = "public_id", nullable = false, unique = true)
    private UUID publicId;

    @Column(name = "committee_name", length = 255)
    private String committeeName;

    @Column(name = "committee_type", length = 64)
    private String committeeType;   // MANAGEMENT_GROUP | SCIENTIFIC_FORUM

    @Column(name = "domain", length = 64)
    private String domain;          // NONE | SMALL_ANIMAL | EQUINE | FARM_ANIMAL | EXOTIC

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "role", length = 32)
    private String role;

    @Column(name = "role_title", length = 255)
    private String roleTitle;

    @Column(name = "honorific", length = 32)
    private String honorific;

    @Column(name = "first_name", length = 128, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 128, nullable = false)
    private String lastName;

    @Column(name = "org_name", length = 255)
    private String orgName;

    @Column(name = "title_at_org", length = 512)
    private String titleAtOrg;

    @Column(name = "email", length = 320)
    private String email;

    @Column(name = "contact_phone", length = 32)
    private String contactPhone;

    @Column(name = "location", length = 512)
    private String location;

    @Column(name = "website_url", length = 1024)
    private String websiteUrl;

    @Column(name = "image_url", length = 1024)
    private String imageUrl;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    public CommitteeMember() {
    }

    public CommitteeMember(Long id, UUID publicId, String committeeName, String committeeType, String domain, Integer displayOrder, String role, String roleTitle, String honorific, String firstName, String lastName, String orgName, String titleAtOrg, String email, String contactPhone, String location, String websiteUrl, String imageUrl, LocalDate startDate, LocalDate endDate, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.publicId = publicId;
        this.committeeName = committeeName;
        this.committeeType = committeeType;
        this.domain = domain;
        this.displayOrder = displayOrder;
        this.role = role;
        this.roleTitle = roleTitle;
        this.honorific = honorific;
        this.firstName = firstName;
        this.lastName = lastName;
        this.orgName = orgName;
        this.titleAtOrg = titleAtOrg;
        this.email = email;
        this.contactPhone = contactPhone;
        this.location = location;
        this.websiteUrl = websiteUrl;
        this.imageUrl = imageUrl;
        this.startDate = startDate;
        this.endDate = endDate;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getPublicId() {
        return publicId;
    }

    public void setPublicId(UUID publicId) {
        this.publicId = publicId;
    }

    public String getCommitteeName() {
        return committeeName;
    }

    public void setCommitteeName(String committeeName) {
        this.committeeName = committeeName;
    }

    public String getCommitteeType() {
        return committeeType;
    }

    public void setCommitteeType(String committeeType) {
        this.committeeType = committeeType;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRoleTitle() {
        return roleTitle;
    }

    public void setRoleTitle(String roleTitle) {
        this.roleTitle = roleTitle;
    }

    public String getHonorific() {
        return honorific;
    }

    public void setHonorific(String honorific) {
        this.honorific = honorific;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getTitleAtOrg() {
        return titleAtOrg;
    }

    public void setTitleAtOrg(String titleAtOrg) {
        this.titleAtOrg = titleAtOrg;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isActiveOn(LocalDate date) {
        // active if started and not ended as of 'date'
        boolean started = (startDate == null) || !startDate.isAfter(date);
        boolean notEnded = (endDate == null) || endDate.isAfter(date.minusDays(0));
        return started && notEnded;
    }

    public void endOn(LocalDate date) {
        this.endDate = date;
    }

    @Override
    public String toString() {
        return "CommitteeMember{" +
                "id=" + id +
                ", publicId=" + publicId +
                ", committeeName='" + committeeName + '\'' +
                ", committeeType='" + committeeType + '\'' +
                ", domain='" + domain + '\'' +
                ", displayOrder=" + displayOrder +
                ", role='" + role + '\'' +
                ", roleTitle='" + roleTitle + '\'' +
                ", honorific='" + honorific + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", orgName='" + orgName + '\'' +
                ", titleAtOrg='" + titleAtOrg + '\'' +
                ", email='" + email + '\'' +
                ", contactPhone='" + contactPhone + '\'' +
                ", location='" + location + '\'' +
                ", websiteUrl='" + websiteUrl + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
