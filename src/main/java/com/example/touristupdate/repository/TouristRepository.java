package com.example.touristupdate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.touristupdate.entity.Tourist;

public interface TouristRepository extends JpaRepository<Tourist, Long> {

}