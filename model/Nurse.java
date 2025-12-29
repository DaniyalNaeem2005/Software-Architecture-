package model;

/**
 * Represents a Nurse.
 */
public class Nurse extends Clinician {


    private int nurseID;
    private String contactNumber;
    private String name;
    private String email;
    private String department;


    public Nurse(int nurseID,
                 String name,
                 String contactNumber,
                 String email,
                 String department) {


        super();

        this.nurseID = nurseID;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.department = department;
    }


    public int getNurseID() {
        return nurseID;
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

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return nurseID + " - " + name + " (" + department + ")";
    }
}
