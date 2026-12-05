package com.example.Blood_Bank_Inventory_Management_System.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.Blood_Bank_Inventory_Management_System.Model.BloodBankEntity;
import com.example.Blood_Bank_Inventory_Management_System.Service.BloodBankService;

@CrossOrigin("*")
@RestController
@RequestMapping("/api")

public class BloodBankController {

    private final BloodBankService service;

    public BloodBankController(BloodBankService service) {
        this.service = service;
    }

    @PostMapping("/blood-units")
    public BloodBankEntity addBloodUnit(@RequestBody BloodBankEntity unit) {
        return service.addBloodUnit(unit);
    }

    @GetMapping("/blood-units")
    public List<BloodBankEntity> getAllBloodUnits() {
        return service.getAllBloodUnits();
    }

    @GetMapping("/blood-units/{id}")
    public BloodBankEntity getBloodUnitById(@PathVariable Long id) {
        return service.getBloodUnitById(id);
    }

    @PutMapping("/blood-units/{id}")
    public BloodBankEntity updateBloodUnit(@PathVariable Long id, @RequestBody BloodBankEntity unit) {
        return service.updateBloodUnit(id, unit);
    }

    @DeleteMapping("/blood-units/{id}")
    public String deleteBloodUnit(@PathVariable Long id) {
        return service.deleteBloodUnit(id);
    }
}