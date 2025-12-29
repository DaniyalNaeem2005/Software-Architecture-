package model;

public class Patient {

    private int patientID;
    private int recordID;
    private String diagnosis;
    private String medicalHistory;
    private String vitals;
    private String notes;

    // Constructor
    public Patient(int patientID,
                   int recordID,
                   String diagnosis,
                   String medicalHistory,
                   String vitals,
                   String notes) {

        this.patientID = patientID;
        this.recordID = recordID;
        this.diagnosis = diagnosis;
        this.medicalHistory = medicalHistory;
        this.vitals = vitals;
        this.notes = notes;
    }


    public int getPatientID() {
        return patientID;
    }

    public int getRecordID() {
        return recordID;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public String getVitals() {
        return vitals;
    }

    public String getNotes() {
        return notes;
    }
}
