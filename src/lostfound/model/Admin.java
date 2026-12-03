package lostfound.model;

public class Admin extends User implements Manageable {
    private String designation;

    public Admin(String id, String name, String email, String passwordHash, String phone, String designation) {
        super(id, name, email, passwordHash, phone);
        this.designation = designation;
    }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    @Override public String getRole() { return "ADMIN"; }
    @Override public String getDashboardTitle() { return "Admin Dashboard"; }
    @Override public String getExtraInfo() { return "Designation: " + designation; }
    @Override public boolean canVerifyClaims() { return true; }
    @Override public boolean canDeleteItems() { return true; }
}