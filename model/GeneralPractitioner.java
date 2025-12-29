package model;

/**
 * Represents a General Practitioner (GP).
 */
public class GeneralPractitioner extends Clinician {


    private int gpID;
    private String name;
    private String contactNumber;
    private String email;


    public GeneralPractitioner(int gpID,
                               String name,
                               String contactNumber,
                               String email) {


        super();

        this.gpID = gpID;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
    }


    public int getGpID() {
        return gpID;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return gpID + " - " + name;
    }
}
