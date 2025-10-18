package com.udea.droolrules.model;

public class FlightResponse {

    private boolean approved;                   // Resultado general
    private double discount;                    // Descuento aplicado (porcentaje)
    private double compensationAmount;          // Compensación en dólares
    private boolean upgradedToBusiness;         // Ascenso a clase ejecutiva
    private boolean checkInPriority;            // Check-in prioritario
    private boolean vipLoungeAccess;            // Acceso VIP
    private boolean emergencyExitAssigned;      // Asiento de emergencia asignado
    private boolean preferentialSeatAssigned;   // Asiento familiar asignado
    private boolean luggageAllowed = true;      // Equipaje permitido (por defecto sí)
    private boolean eligibleForUpgrade = true;  // Elegible para upgrade
    private int loyaltyPointsAdded;             // Puntos extra de lealtad
    private String message;                     // Mensajes concatenados

    // ======================
    // Getters y Setters
    // ======================

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getCompensationAmount() {
        return compensationAmount;
    }

    public void setCompensationAmount(double compensationAmount) {
        this.compensationAmount = compensationAmount;
    }

    public boolean isUpgradedToBusiness() {
        return upgradedToBusiness;
    }

    public void setUpgradedToBusiness(boolean upgradedToBusiness) {
        this.upgradedToBusiness = upgradedToBusiness;
    }

    public boolean isCheckInPriority() {
        return checkInPriority;
    }

    public void setCheckInPriority(boolean checkInPriority) {
        this.checkInPriority = checkInPriority;
    }

    public boolean isVipLoungeAccess() {
        return vipLoungeAccess;
    }

    public void setVipLoungeAccess(boolean vipLoungeAccess) {
        this.vipLoungeAccess = vipLoungeAccess;
    }

    public boolean isEmergencyExitAssigned() {
        return emergencyExitAssigned;
    }

    public void setEmergencyExitAssigned(boolean emergencyExitAssigned) {
        this.emergencyExitAssigned = emergencyExitAssigned;
    }

    public boolean isPreferentialSeatAssigned() {
        return preferentialSeatAssigned;
    }

    public void setPreferentialSeatAssigned(boolean preferentialSeatAssigned) {
        this.preferentialSeatAssigned = preferentialSeatAssigned;
    }

    public boolean isLuggageAllowed() {
        return luggageAllowed;
    }

    public void setLuggageAllowed(boolean luggageAllowed) {
        this.luggageAllowed = luggageAllowed;
    }

    public boolean isEligibleForUpgrade() {
        return eligibleForUpgrade;
    }

    public void setEligibleForUpgrade(boolean eligibleForUpgrade) {
        this.eligibleForUpgrade = eligibleForUpgrade;
    }

    public int getLoyaltyPointsAdded() {
        return loyaltyPointsAdded;
    }

    public void setLoyaltyPointsAdded(int loyaltyPointsAdded) {
        this.loyaltyPointsAdded = loyaltyPointsAdded;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // ======================
    // toString (útil para depurar)
    // ======================
    @Override
    public String toString() {
        return "FlightResponse{" +
                "approved=" + approved +
                ", discount=" + discount +
                ", compensationAmount=" + compensationAmount +
                ", upgradedToBusiness=" + upgradedToBusiness +
                ", checkInPriority=" + checkInPriority +
                ", vipLoungeAccess=" + vipLoungeAccess +
                ", emergencyExitAssigned=" + emergencyExitAssigned +
                ", preferentialSeatAssigned=" + preferentialSeatAssigned +
                ", luggageAllowed=" + luggageAllowed +
                ", eligibleForUpgrade=" + eligibleForUpgrade +
                ", loyaltyPointsAdded=" + loyaltyPointsAdded +
                ", message='" + message + '\'' +
                '}';
    }
}
