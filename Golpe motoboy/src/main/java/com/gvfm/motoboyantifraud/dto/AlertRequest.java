
package com.gvfm.motoboyantifraud.dto;

import jakarta.validation.constraints.NotBlank;

public class AlertRequest {
    @NotBlank
    private String phoneNumber;
    @NotBlank
    private String contactMethod;
    @NotBlank
    private String messageSummary;

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getContactMethod() { return contactMethod; }
    public void setContactMethod(String contactMethod) { this.contactMethod = contactMethod; }
    public String getMessageSummary() { return messageSummary; }
    public void setMessageSummary(String messageSummary) { this.messageSummary = messageSummary; }
}
