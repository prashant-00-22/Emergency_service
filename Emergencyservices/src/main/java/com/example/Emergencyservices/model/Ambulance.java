package com.example.Emergencyservices.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ambulances")
public class Ambulance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String driverName;

    @Column(unique = true, length = 255)
    private String driverEmail;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @Column(nullable = false)
    private boolean available = true;

    @Column(length = 64)
    private String vehicleNumber;

    @Column(length = 64)
    private String vehicleType;

    @Column(length = 128)
    private String vehicleModel;

    @Column(length = 8)
    private String vehicleYear;

    @Column(length = 128)
    private String serviceCity;

    @Column(length = 64)
    private String serviceState;

    @Column(length = 24)
    private String serviceZip;

    @Column(length = 8)
    private String hoursStart;

    @Column(length = 8)
    private String hoursEnd;

    @Column(columnDefinition = "TEXT")
    private String certificationsJson;

    @Column(columnDefinition = "TEXT")
    private String equipmentJson;

    @Column(columnDefinition = "TEXT")
    private String capabilitiesJson;

    public Ambulance() {}

    public Ambulance(String driverName, double latitude, double longitude, boolean available) {
        this.driverName = driverName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverEmail() {
        return driverEmail;
    }

    public void setDriverEmail(String driverEmail) {
        this.driverEmail = driverEmail;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public String getVehicleYear() {
        return vehicleYear;
    }

    public void setVehicleYear(String vehicleYear) {
        this.vehicleYear = vehicleYear;
    }

    public String getServiceCity() {
        return serviceCity;
    }

    public void setServiceCity(String serviceCity) {
        this.serviceCity = serviceCity;
    }

    public String getServiceState() {
        return serviceState;
    }

    public void setServiceState(String serviceState) {
        this.serviceState = serviceState;
    }

    public String getServiceZip() {
        return serviceZip;
    }

    public void setServiceZip(String serviceZip) {
        this.serviceZip = serviceZip;
    }

    public String getHoursStart() {
        return hoursStart;
    }

    public void setHoursStart(String hoursStart) {
        this.hoursStart = hoursStart;
    }

    public String getHoursEnd() {
        return hoursEnd;
    }

    public void setHoursEnd(String hoursEnd) {
        this.hoursEnd = hoursEnd;
    }

    public String getCertificationsJson() {
        return certificationsJson;
    }

    public void setCertificationsJson(String certificationsJson) {
        this.certificationsJson = certificationsJson;
    }

    public String getEquipmentJson() {
        return equipmentJson;
    }

    public void setEquipmentJson(String equipmentJson) {
        this.equipmentJson = equipmentJson;
    }

    public String getCapabilitiesJson() {
        return capabilitiesJson;
    }

    public void setCapabilitiesJson(String capabilitiesJson) {
        this.capabilitiesJson = capabilitiesJson;
    }
}
