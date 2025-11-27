
package com.gvfm.motoboyantifraud.dto;

import jakarta.validation.constraints.NotBlank;

public class VerificationRequest {
    @NotBlank
    private String claimType;
    @NotBlank
    private String narrative;

    public String getClaimType() { return claimType; }
    public void setClaimType(String claimType) { this.claimType = claimType; }
    public String getNarrative() { return narrative; }
    public void setNarrative(String narrative) { this.narrative = narrative; }
}
