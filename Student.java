public class Student {
    private String firstName;
    private String lastName;
    private String email;
    private boolean isGraduated;
    
    public Student(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.isGraduated = false;
    }
    
    public String getEmail() { return email; }
    public boolean isGraduated() { return isGraduated; }
    public void setGraduated(boolean graduated) { this.isGraduated = graduated; }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    @Override
    public String toString() {
        return getFullName() + " (" + email + ")";
    }
}
