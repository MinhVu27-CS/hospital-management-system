public class Patient extends User{
    private String treatment_notes;

    public Patient(int id, String username, String password, String name, String email, String treatment_notes) {
        super(id,username,password,name,email);
        this.treatment_notes = treatment_notes;
    }

    public String getTreatment_notes() {
        return treatment_notes;
    }
    public void setTreatment_notes(String treatment_notes) {
        this.treatment_notes = treatment_notes;
    }

    @Override
    public String toString() {
        return id + "," + username + "," + password + "," + name + "," + email + "," + treatment_notes;
    }

}
