package com.example.Blood_Bank_Inventory_Management_System.Model;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "BloodUnit")
public class BloodBankEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bloodUnitId;

    private String bloodGroup;
    private String componentType;
    private Integer unitQuantity;
    private String donorName;
    private LocalDate collectionDate;
    private LocalDate expiryDate;
    private String storageLocation;

    public BloodBankEntity() {
    }

    public BloodBankEntity(Long bloodUnitId, String bloodGroup, String componentType, Integer unitQuantity,
            String donorName, LocalDate collectionDate, LocalDate expiryDate, String storageLocation) {
        this.bloodUnitId = bloodUnitId;
        this.bloodGroup = bloodGroup;
        this.componentType = componentType;
        this.unitQuantity = unitQuantity;
        this.donorName = donorName;
        this.collectionDate = collectionDate;
        this.expiryDate = expiryDate;
        this.storageLocation = storageLocation;
    }

    public Long getBloodUnitId() {
        return bloodUnitId;
    }

    public void setBloodUnitId(Long bloodUnitId) {
        this.bloodUnitId = bloodUnitId;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getComponentType() {
        return componentType;
    }

    public void setComponentType(String componentType) {
        this.componentType = componentType;
    }

    public Integer getUnitQuantity() {
        return unitQuantity;
    }

    public void setUnitQuantity(Integer unitQuantity) {
        this.unitQuantity = unitQuantity;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public LocalDate getCollectionDate() {
        return collectionDate;
    }

    public void setCollectionDate(LocalDate collectionDate) {
        this.collectionDate = collectionDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }
}