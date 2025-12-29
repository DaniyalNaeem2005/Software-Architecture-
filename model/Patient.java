package model;

import java.time.LocalDate;

public class Patient {


    private int patientID;
    private String name;
    private String contact;
    private String email;
    private LocalDate dateOfBirth;
    private String gender;

    // Constructor
    public Patient(int patientID,
                   String name,
                   String contact,
                   String email,
                   LocalDate dateOfBirth,
                   String gender) {

        this.patientID = patientID;
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
    }

    // Getters
    public int getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getGender() {
        return gender;
    }
}
