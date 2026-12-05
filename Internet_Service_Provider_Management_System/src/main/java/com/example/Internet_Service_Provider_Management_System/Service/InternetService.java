package com.example.Internet_Service_Provider_Management_System.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;


import com.example.Internet_Service_Provider_Management_System.DAO.InternetDAO;
import com.example.Internet_Service_Provider_Management_System.Model.InternetEntity;

@Service 
public class InternetService {
    private final InternetDAO dao;

    public InternetService(InternetDAO dao) {
        this.dao = dao;
    }
    //adding internet plan to the datbase
    public InternetEntity addInternetPlan(InternetEntity plan){
        return dao.addInternetPlan(plan);
    }
    //display all plans 
     public List<InternetEntity> AllPlans(){
        return dao.AllPlans();
    }
    //get plan by plan ID 
    public InternetEntity PlanByID(int planId){
        return dao.PlanByID(planId);
    }
    //update plan by plan id
     public InternetEntity update(int id,InternetEntity plan){
        return dao.update(id,plan);
    }
    //delete by plan id
     public void deleteByID( int planID){
     dao.deleteByID(planID);
   }

}
