package model;

import java.time.LocalDate;

public class Prescription {


    private int prescriptionID;
    private int patientID;
    private int doctorID;
    private String medication;
    private String dosage;
    private LocalDate dateIssued;
    private String refillStatus;


    public Prescription(int prescriptionID,
                        int patientID,
                        int doctorID,
                        String medication,
                        String dosage,
                        LocalDate dateIssued,
                        String refillStatus) {

        this.prescriptionID = prescriptionID;
        this.patientID = patientID;
        this.doctorID = doctorID;
        this.medication = medication;
        this.dosage = dosage;
        this.dateIssued = dateIssued;
        this.refillStatus = refillStatus;
    }


    public int getPrescriptionID() {
        return prescriptionID;
    }

    public int getPatientID() {
        return patientID;
    }

    public int getDoctorID() {
        return doctorID;
    }

    public String getMedication() {
        return medication;
    }

    public String getDosage() {
        return dosage;
    }

    public LocalDate getDateIssued() {
        return dateIssued;
    }

    public String getRefillStatus() {
        return refillStatus;
    }


    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public void setRefillStatus(String refillStatus) {
        this.refillStatus = refillStatus;
    }
}
