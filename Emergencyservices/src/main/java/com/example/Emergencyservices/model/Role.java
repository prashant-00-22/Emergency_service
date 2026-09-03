package com.example.Emergencyservices.model;

public enum Role {
    PATIENT,
    HOSPITAL,
    /** Legacy alias in DB; prefer AMBULANCE for new accounts */
    DRIVER,
    AMBULANCE
}
