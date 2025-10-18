package com.udea.droolrules.model;

public class FlightRequest {

    private Passenger passenger;
    private boolean international;
    private String season;
    private double luggageWeight;
    private double flightDurationHours;
    private int flightDelayMinutes;
    private String seatPreference;
    private boolean emergencyExitAvailable;

    // Getters y Setters
    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public boolean isInternational() {
        return international;
    }

    public void setInternational(boolean international) {
        this.international = international;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public double getLuggageWeight() {
        return luggageWeight;
    }

    public void setLuggageWeight(double luggageWeight) {
        this.luggageWeight = luggageWeight;
    }

    public double getFlightDurationHours() {
        return flightDurationHours;
    }

    public void setFlightDurationHours(double flightDurationHours) {
        this.flightDurationHours = flightDurationHours;
    }

    public int getFlightDelayMinutes() {
        return flightDelayMinutes;
    }

    public void setFlightDelayMinutes(int flightDelayMinutes) {
        this.flightDelayMinutes = flightDelayMinutes;
    }

    public String getSeatPreference() {
        return seatPreference;
    }

    public void setSeatPreference(String seatPreference) {
        this.seatPreference = seatPreference;
    }

    public boolean isEmergencyExitAvailable() {
        return emergencyExitAvailable;
    }

    public void setEmergencyExitAvailable(boolean emergencyExitAvailable) {
        this.emergencyExitAvailable = emergencyExitAvailable;
    }
}
