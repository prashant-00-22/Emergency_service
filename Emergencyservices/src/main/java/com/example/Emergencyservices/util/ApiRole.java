package com.example.Emergencyservices.util;

import com.example.Emergencyservices.model.Role;

public final class ApiRole {

    private ApiRole() {
    }

    /** Frontend expects AMBULANCE; preserve legacy DRIVER in DB. */
    public static String toApiString(Role role) {
        if (role == null) {
            return "PATIENT";
        }
        if (role == Role.DRIVER || role == Role.AMBULANCE) {
            return "AMBULANCE";
        }
        return role.name();
    }
}
