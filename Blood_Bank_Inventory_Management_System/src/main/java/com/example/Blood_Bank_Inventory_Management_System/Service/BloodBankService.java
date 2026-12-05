package com.example.Blood_Bank_Inventory_Management_System.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Blood_Bank_Inventory_Management_System.Model.BloodBankEntity;
import com.example.Blood_Bank_Inventory_Management_System.Repository.BloodBankRepository;

@Service
public class BloodBankService {

    private final BloodBankRepository repository;

    public BloodBankService(BloodBankRepository repository) {
        this.repository = repository;
    }

    // Add blood unit (checks duplicate record)
    public BloodBankEntity addBloodUnit(BloodBankEntity unit) {
        boolean exists = repository.existsByDonorNameAndBloodGroupAndComponentTypeAndCollectionDate(
                unit.getDonorName(), unit.getBloodGroup(), unit.getComponentType(), unit.getCollectionDate());
        if (exists) {
            throw new RuntimeException("Duplicate blood unit record already exists");
        }
        return repository.save(unit);
    }

    // Get all blood units
    public List<BloodBankEntity> getAllBloodUnits() {
        return repository.findAll();
    }

    // Get blood unit by ID (handles invalid ID)
    public BloodBankEntity getBloodUnitById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid blood unit ID: " + id));
    }

    // Update blood unit (handles invalid ID)
    public BloodBankEntity updateBloodUnit(Long id, BloodBankEntity newUnit) {
        BloodBankEntity oldUnit = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid blood unit ID: " + id));

        oldUnit.setBloodGroup(newUnit.getBloodGroup());
        oldUnit.setComponentType(newUnit.getComponentType());
        oldUnit.setUnitQuantity(newUnit.getUnitQuantity());
        oldUnit.setDonorName(newUnit.getDonorName());
        oldUnit.setCollectionDate(newUnit.getCollectionDate());
        oldUnit.setExpiryDate(newUnit.getExpiryDate());
        oldUnit.setStorageLocation(newUnit.getStorageLocation());

        return repository.save(oldUnit);
    }

    // Delete blood unit (handles invalid ID)
    public String deleteBloodUnit(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Invalid blood unit ID: " + id);
        }
        repository.deleteById(id);
        return "Blood unit deleted successfully";
    }
}