package com.example.Internet_Service_Provider_Management_System.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Internet_Service_Provider_Management_System.Model.InternetEntity;
import com.example.Internet_Service_Provider_Management_System.Service.InternetService;

@RestController 
@CrossOrigin ("*")
@RequestMapping ("/internet")
public class InternetController {
    private final InternetService service;

    public InternetController(InternetService service) {
        this.service = service;
    }
    //creating api to insert the data into database
    @PostMapping ("/internetplans")
    public InternetEntity addInternetPlan(@RequestBody InternetEntity plan){
        return service.addInternetPlan(plan);
    }
    //display all internet plans 
    @GetMapping ("/displayAllPlans")
    public List<InternetEntity> AllPlans(){
        return service.AllPlans();
    }
    //get plan by plan ID
    @GetMapping ("/displayPlan/{planId}")
    public InternetEntity PlanByID(@PathVariable int planId){
        return service.PlanByID(planId);
    }
    //update plan by plan id
   @PutMapping("/updatePlan/{id}")
    public InternetEntity updatePlan(@PathVariable int id, @RequestBody InternetEntity plan) {
    return service.update(id, plan);
   }
   //delete plan by id
   @DeleteMapping ("/deletePlan/{planID}")
   public void deleteByID(@PathVariable int planID){
     service.deleteByID(planID);
   }



    
    
}
