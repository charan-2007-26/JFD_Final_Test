package com.example.Internet_Service_Provider_Management_System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Internet_Service_Provider_Management_System.Model.InternetEntity;

@Repository 
public interface InternetRepository extends JpaRepository<InternetEntity,Integer> {
    

    
}
