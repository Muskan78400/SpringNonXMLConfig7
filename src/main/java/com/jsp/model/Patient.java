package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Patient {

    private int patientId = 201;
    private String name = "Rahul";
    private String disease = "Fever";

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public String getDisease() {
        return disease;
    }

    public void admit() {
        System.out.println(name + " admitted for " + disease);
    }

    public void discharge() {
        System.out.println(name + " discharged successfully");
    }
}
