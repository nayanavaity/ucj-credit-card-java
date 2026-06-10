package com.icici.ucj.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * JPA Entity - Credit Card Application
 * ICICI Bank UCJ Platform
 * Author: Nayana Vaity
 */
@Entity
@Table(name = "UCJ_APPLICATIONS",
       indexes = {
           @Index(name = "idx_pan",    columnList = "PAN_NUMBER"),
           @Index(name = "idx_status", columnList = "STATUS"),
           @Index(name = "idx_date",   columnList = "CREATED_DATE")
       })
public class CreditCardApplication {

    public enum Status {
        PENDING, UNDER_REVIEW, CREDIT_CHECK, APPROVED, REJECTED, CANCELLED, DISBURSED
    }

    public enum CardType {
        CORAL, PLATINUM, SAPPHIRO, EMERALDE, RUBYX
    }

    public enum Channel {
        ONLINE, BRANCH, DSA, MOBILE_APP, API
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "UCJ_SEQ")
    @SequenceGenerator(name = "UCJ_SEQ", sequenceName = "UCJ_APP_SEQ", allocationSize = 1)
    @Column(name = "APPLICATION_ID")
    private Long id;

    @Column(name = "APPLICATION_REF", unique = true, length = 20)
    private String applicationRef;

    @NotBlank @Size(max = 50)
    @Column(name = "FIRST_NAME", nullable = false)
    private String firstName;

    @NotBlank @Size(max = 50)
    @Column(name = "LAST_NAME", nullable = false)
    private String lastName;

    @NotNull
    @Column(name = "DATE_OF_BIRTH", nullable = false)
    private LocalDate dateOfBirth;

    @NotBlank
    @Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid PAN format")
    @Column(name = "PAN_NUMBER", nullable = false, length = 10)
    private String panNumber;

    @NotBlank
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid mobile number")
    @Column(name = "MOBILE_NUMBER", nullable = false, length = 10)
    private String mobileNumber;

    @Email
    @Column(name = "EMAIL_ADDRESS", length = 100)
    private String emailAddress;

    @NotBlank
    @Column(name = "EMPLOYMENT_TYPE", nullable = false, length = 30)
    private String employmentType;

    @Column(name = "EMPLOYER_NAME", length = 100)
    private String employerName;

    @NotNull
    @Min(value = 100000, message = "Minimum annual income Rs.1,00,000 required")
    @Column(name = "ANNUAL_INCOME", nullable = false, precision = 12, scale = 2)
    private BigDecimal annualIncome;

    @Enumerated(EnumType.STRING)
    @Column(name = "CARD_TYPE", nullable = false, length = 20)
    private CardType cardType;

    @Enumerated(EnumType.STRING)
    @Column(name = "CHANNEL", length = 20)
    private Channel channel = Channel.ONLINE;

    @Column(name = "ADDRESS_LINE1", length = 200)
    private String addressLine1;

    @Column(name = "CITY", length = 50)
    private String city;

    @Pattern(regexp = "^\\d{6}$", message = "Invalid pincode")
    @Column(name = "PINCODE", length = 6)
    private String pincode;

    @Column(name = "STATE", length = 50)
    private String state;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 20)
    private Status status = Status.PENDING;

    @Column(name = "CREDIT_SCORE")
    private Integer creditScore;

    @Column(name = "ASSIGNED_AGENT_ID", length = 20)
    private String assignedAgentId;

    @Column(name = "REJECTION_REASON", length = 500)
    private String rejectionReason;

    @Column(name = "CREATED_DATE", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "UPDATED_DATE")
    private LocalDateTime updatedDate;

    @PrePersist
    protected void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }

    // Business Methods
    public boolean isEligibleForCard() {
        if (this.annualIncome == null) return false;
        return switch (this.cardType) {
            case CORAL    -> annualIncome.compareTo(new BigDecimal("250000")) >= 0;
            case PLATINUM -> annualIncome.compareTo(new BigDecimal("500000")) >= 0;
            case SAPPHIRO -> annualIncome.compareTo(new BigDecimal("750000")) >= 0;
            case EMERALDE,
                 RUBYX    -> annualIncome.compareTo(new BigDecimal("1000000")) >= 0;
        };
    }

    public String getFullName() { return firstName + " " + lastName; }

    // Getters and Setters
    public Long getId() { return id; }
    public String getApplicationRef() { return applicationRef; }
    public void setApplicationRef(String v) { this.applicationRef = v; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { this.lastName = v; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate v) { this.dateOfBirth = v; }
    public String getPanNumber() { return panNumber; }
    public void setPanNumber(String v) { this.panNumber = v.toUpperCase(); }
    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String v) { this.mobileNumber = v; }
    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String v) { this.emailAddress = v; }
    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String v) { this.employmentType = v; }
    public String getEmployerName() { return employerName; }
    public void setEmployerName(String v) { this.employerName = v; }
    public BigDecimal getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(BigDecimal v) { this.annualIncome = v; }
    public CardType getCardType() { return cardType; }
    public void setCardType(CardType v) { this.cardType = v; }
    public Channel getChannel() { return channel; }
    public void setChannel(Channel v) { this.channel = v; }
    public String getCity() { return city; }
    public void setCity(String v) { this.city = v; }
    public String getPincode() { return pincode; }
    public void setPincode(String v) { this.pincode = v; }
    public String getState() { return state; }
    public void setState(String v) { this.state = v; }
    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String v) { this.addressLine1 = v; }
    public Status getStatus() { return status; }
    public void setStatus(Status v) { this.status = v; }
    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer v) { this.creditScore = v; }
    public String getAssignedAgentId() { return assignedAgentId; }
    public void setAssignedAgentId(String v) { this.assignedAgentId = v; }
    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String v) { this.rejectionReason = v; }
    public LocalDateTime getCreatedDate() { return createdDate; }
    public LocalDateTime getUpdatedDate() { return updatedDate; }
}
