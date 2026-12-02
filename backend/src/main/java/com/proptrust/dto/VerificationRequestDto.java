package com.proptrust.dto;

public class VerificationRequestDto {
    private String ownershipDocUrl;
    private String identityProofUrl;
    private String taxReceiptUrl;
    private String reraRegistrationNumber;

    public VerificationRequestDto() {}

    public String getOwnershipDocUrl() {
        return ownershipDocUrl;
    }

    public void setOwnershipDocUrl(String ownershipDocUrl) {
        this.ownershipDocUrl = ownershipDocUrl;
    }

    public String getIdentityProofUrl() {
        return identityProofUrl;
    }

    public void setIdentityProofUrl(String identityProofUrl) {
        this.identityProofUrl = identityProofUrl;
    }

    public String getTaxReceiptUrl() {
        return taxReceiptUrl;
    }

    public void setTaxReceiptUrl(String taxReceiptUrl) {
        this.taxReceiptUrl = taxReceiptUrl;
    }

    public String getReraRegistrationNumber() {
        return reraRegistrationNumber;
    }

    public void setReraRegistrationNumber(String reraRegistrationNumber) {
        this.reraRegistrationNumber = reraRegistrationNumber;
    }
}
