package com.example.Internet_Service_Provider_Management_System.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.Internet_Service_Provider_Management_System.Model.InternetEntity;
import com.example.Internet_Service_Provider_Management_System.Repository.InternetRepository;

@Component 
public class InternetDAO {
    private final InternetRepository repository;
    //Internet DAo Constructor

    public InternetDAO(InternetRepository repository) {
        this.repository = repository;
    }
     //adding internet plan to the datbase
    public InternetEntity addInternetPlan(InternetEntity plan){
        return repository.save(plan);
    }
    //display all plans 
     public List<InternetEntity> AllPlans(){
        return repository.findAll();
    }
    //get plan by plan ID 
    public InternetEntity PlanByID(int planId){
        return repository.findById(planId).orElse(null);
    }
    //update plan by plan id
    public InternetEntity update(int id, InternetEntity plan) {
    InternetEntity oldplan = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Plan not found with id: " + id));
    oldplan.setPlanName(plan.getPlanName());
    oldplan.setSpeedMbps(plan.getSpeedMbps());
    oldplan.setMonthlyPrice(plan.getMonthlyPrice());
    oldplan.setDataLimitGB(plan.getDataLimitGB());
    oldplan.setValidityDays(plan.getValidityDays());
    oldplan.setConnectionType(plan.getConnectionType());
    oldplan.setActive(plan.isActive());
    return repository.save(oldplan);
}
//delete by plan id
     public void deleteByID( int planID){
     repository.deleteById(planID);
   }

}
