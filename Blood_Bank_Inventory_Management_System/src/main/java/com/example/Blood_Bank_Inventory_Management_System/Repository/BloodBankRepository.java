package com.example.Blood_Bank_Inventory_Management_System.Repository;

import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Blood_Bank_Inventory_Management_System.Model.BloodBankEntity;

public interface BloodBankRepository extends JpaRepository<BloodBankEntity, Long> {
    boolean existsByDonorNameAndBloodGroupAndComponentTypeAndCollectionDate(
            String donorName, String bloodGroup, String componentType, LocalDate collectionDate);
}