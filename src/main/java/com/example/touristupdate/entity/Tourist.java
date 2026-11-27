package com.example.touristupdate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Tourist {

    @Id
    private Long id;

    private String name;
    private String visitedDestination;
    private String contact;

    public Tourist() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVisitedDestination() {
        return visitedDestination;
    }

    public void setVisitedDestination(String visitedDestination) {
        this.visitedDestination = visitedDestination;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}