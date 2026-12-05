package com.example.Blood_Bank_Inventory_Management_System.DAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import com.example.Blood_Bank_Inventory_Management_System.Model.BloodBankEntity;
import com.example.Blood_Bank_Inventory_Management_System.Repository.BloodBankRepository;

@Component
public class BloodBankDAO {

    private final BloodBankRepository repository;

    public BloodBankDAO(BloodBankRepository repository) {
        this.repository = repository;
    }

    public BloodBankEntity save(BloodBankEntity unit) {
        return repository.save(unit);
    }

    public List<BloodBankEntity> findAll() {
        return repository.findAll();
    }

    public Optional<BloodBankEntity> findById(Long id) {
        return repository.findById(id);
    }

    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public boolean isDuplicate(String donorName, String bloodGroup, String componentType, LocalDate collectionDate) {
        return repository.existsByDonorNameAndBloodGroupAndComponentTypeAndCollectionDate(
                donorName, bloodGroup, componentType, collectionDate);
    }
}