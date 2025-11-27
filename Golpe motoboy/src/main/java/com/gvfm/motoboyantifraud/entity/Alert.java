
package com.gvfm.motoboyantifraud.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phoneNumber;
    private String contactMethod;
    @Column(length = 1000)
    private String messageSummary;
    private boolean suspectedMotoboy;
    private int riskScore;
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getContactMethod() { return contactMethod; }
    public void setContactMethod(String contactMethod) { this.contactMethod = contactMethod; }
    public String getMessageSummary() { return messageSummary; }
    public void setMessageSummary(String messageSummary) { this.messageSummary = messageSummary; }
    public boolean isSuspectedMotoboy() { return suspectedMotoboy; }
    public void setSuspectedMotoboy(boolean suspectedMotoboy) { this.suspectedMotoboy = suspectedMotoboy; }
    public int getRiskScore() { return riskScore; }
    public void setRiskScore(int riskScore) { this.riskScore = riskScore; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
