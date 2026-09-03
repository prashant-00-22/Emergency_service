package com.example.Emergencyservices.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hospitals")
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @Column(nullable = false)
    private int availableBeds;

    @Column(unique = true, length = 255)
    private String contactEmail;

    @Column(length = 64)
    private String hospitalType;

    @Column(length = 32)
    private String phone;

    @Column(length = 32)
    private String emergencyPhone;

    @Column(length = 512)
    private String website;

    @Column(length = 512)
    private String streetAddress;

    @Column(length = 128)
    private String city;

    @Column(length = 64)
    private String state;

    @Column(length = 24)
    private String zipCode;

    @Column
    private Integer totalBeds;

    @Column
    private Integer occupiedBeds;

    @Column(columnDefinition = "TEXT")
    private String emergencyServicesJson;

    @Column(columnDefinition = "TEXT")
    private String specialtiesJson;

    @Column(columnDefinition = "TEXT")
    private String insuranceProvidersJson;

    // Default constructor
    public Hospital() {}

    // All args constructor
    public Hospital(String name, double latitude, double longitude, int availableBeds) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.availableBeds = availableBeds;
    }

    // Getters and Setters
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

    public int getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(int availableBeds) {
        this.availableBeds = availableBeds;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getHospitalType() {
        return hospitalType;
    }

    public void setHospitalType(String hospitalType) {
        this.hospitalType = hospitalType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmergencyPhone() {
        return emergencyPhone;
    }

    public void setEmergencyPhone(String emergencyPhone) {
        this.emergencyPhone = emergencyPhone;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public Integer getTotalBeds() {
        return totalBeds;
    }

    public void setTotalBeds(Integer totalBeds) {
        this.totalBeds = totalBeds;
    }

    public Integer getOccupiedBeds() {
        return occupiedBeds;
    }

    public void setOccupiedBeds(Integer occupiedBeds) {
        this.occupiedBeds = occupiedBeds;
    }

    public String getEmergencyServicesJson() {
        return emergencyServicesJson;
    }

    public void setEmergencyServicesJson(String emergencyServicesJson) {
        this.emergencyServicesJson = emergencyServicesJson;
    }

    public String getSpecialtiesJson() {
        return specialtiesJson;
    }

    public void setSpecialtiesJson(String specialtiesJson) {
        this.specialtiesJson = specialtiesJson;
    }

    public String getInsuranceProvidersJson() {
        return insuranceProvidersJson;
    }

    public void setInsuranceProvidersJson(String insuranceProvidersJson) {
        this.insuranceProvidersJson = insuranceProvidersJson;
    }
}
