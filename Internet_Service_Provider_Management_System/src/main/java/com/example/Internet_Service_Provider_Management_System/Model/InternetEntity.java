package com.example.Internet_Service_Provider_Management_System.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name = "InternetPlan")
public class InternetEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer planID;
    private String planName;
    private int speedMbps;
    private double monthlyPrice;
    private int dataLimitGB;
    private int validityDays;
    private String connectionType;
    private boolean isActive;
    //parameterize constructor
    public InternetEntity(Integer planID, String planName, int speedMbps, double monthlyPrice, int dataLimitGB,
            int validityDays, String connectionType, boolean isActive) {
        this.planID = planID;
        this.planName = planName;
        this.speedMbps = speedMbps;
        this.monthlyPrice = monthlyPrice;
        this.dataLimitGB = dataLimitGB;
        this.validityDays = validityDays;
        this.connectionType = connectionType;
        this.isActive = isActive;
    }
    public InternetEntity() {
    }
    public Integer getPlanID() {
        return planID;
    }
    public void setPlanID(Integer planID) {
        this.planID = planID;
    }
    public String getPlanName() {
        return planName;
    }
    public void setPlanName(String planName) {
        this.planName = planName;
    }
    public int getSpeedMbps() {
        return speedMbps;
    }
    public void setSpeedMbps(int speedMbps) {
        this.speedMbps = speedMbps;
    }
    public double getMonthlyPrice() {
        return monthlyPrice;
    }
    public void setMonthlyPrice(double monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }
    public int getDataLimitGB() {
        return dataLimitGB;
    }
    public void setDataLimitGB(int dataLimitGB) {
        this.dataLimitGB = dataLimitGB;
    }
    public int getValidityDays() {
        return validityDays;
    }
    public void setValidityDays(int validityDays) {
        this.validityDays = validityDays;
    }
    public String getConnectionType() {
        return connectionType;
    }
    public void setConnectionType(String connectionType) {
        this.connectionType = connectionType;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
    
}
