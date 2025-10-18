package com.udea.droolrules.model;

public class Passenger {

    private String name;                  // Nombre del pasajero
    private int age;                      // Edad
    private double monthlyIncome;         // Ingresos mensuales
    private int creditScore;              // Puntaje crediticio
    private String frequentFlyerStatus;   // Estatus de viajero frecuente: Basic, Silver, Gold, Platinum
    private boolean travelingWithChildren;// Si viaja con niños

    // ======================
    // Getters y Setters
    // ======================

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
    }

    public String getFrequentFlyerStatus() {
        return frequentFlyerStatus;
    }

    public void setFrequentFlyerStatus(String frequentFlyerStatus) {
        this.frequentFlyerStatus = frequentFlyerStatus;
    }

    public boolean isTravelingWithChildren() {
        return travelingWithChildren;
    }

    public void setTravelingWithChildren(boolean travelingWithChildren) {
        this.travelingWithChildren = travelingWithChildren;
    }

    // ======================
    // toString (útil para depuración)
    // ======================
    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", monthlyIncome=" + monthlyIncome +
                ", creditScore=" + creditScore +
                ", frequentFlyerStatus='" + frequentFlyerStatus + '\'' +
                ", travelingWithChildren=" + travelingWithChildren +
                '}';
    }
}
