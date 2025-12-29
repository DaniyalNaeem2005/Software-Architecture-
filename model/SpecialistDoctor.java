package model;

/**
 * Represents a Specialist Doctor.
 */
public class SpecialistDoctor extends Clinician {


    private int specialistID;
    private String email;
    private String name;
    private String contactNumber;
    private String specialization;


    public SpecialistDoctor(int specialistID,
                            String name,
                            String email,
                            String contactNumber,
                            String specialization) {


        super();

        this.specialistID = specialistID;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.specialization = specialization;
    }


    public int getSpecialistID() {
        return specialistID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String toString() {
        return specialistID + " - " + name + " (" + specialization + ")";
    }
}
