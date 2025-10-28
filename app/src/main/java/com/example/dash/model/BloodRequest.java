package com.example.dash.model;

public class BloodRequest {
    private int id;
    private String patientName;
    private String bloodType;
    private String status;

    public BloodRequest() {}

    public BloodRequest(String patientName, String bloodType, String status) {
        this.patientName = patientName;
        this.bloodType = bloodType;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
