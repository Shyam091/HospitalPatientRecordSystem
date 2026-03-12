package com.hospital.service;

import com.hospital.patient.Patient;
import java.util.ArrayList;

public class HospitalService {

    ArrayList<Patient> patientList = new ArrayList<>();

    // Add Patient
    public void addPatient(Patient p) {
        patientList.add(p);
        System.out.println("Patient added successfully.");
    }

    // Search Patient
    public void searchPatient(int patientId) {

        boolean found = false;

        for (Patient p : patientList) {
            if (p.getPatientId() == patientId) {
                p.displayPatient();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient not found.");
        }
    }

    // Display All Patients
    public void displayPatients() {

        if (patientList.isEmpty()) {
            System.out.println("No patients available.");
            return;
        }

        for (Patient p : patientList) {
            p.displayPatient();
        }
    }
}