package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Patient;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Patient patient = context.getBean(Patient.class);

        System.out.println("Patient ID: " + patient.getPatientId());
        System.out.println("Name: " + patient.getName());
        System.out.println("Disease: " + patient.getDisease());

        patient.admit();
        patient.discharge();

        context.close();
    }
}
