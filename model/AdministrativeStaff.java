package model;

public class AdministrativeStaff {

    private int staffID;
    private String role;
    private String contactNumber;
    private String email;
    private String name;


    public AdministrativeStaff(int staffID,
                               String name,
                               String role,
                               String contactNumber,
                               String email) {

        this.staffID = staffID;
        this.name = name;
        this.role = role;
        this.contactNumber = contactNumber;
        this.email = email;
    }


    public int getStaffID() {
        return staffID;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {

        return staffID + " - " + name + " (" + role + ")";
    }
}
