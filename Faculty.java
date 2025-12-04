import java.util.*;

public class Faculty {
    private String name;
    private StudyField studyField;
    private List<Student> students;
    
    public Faculty(String name, StudyField studyField) {
        this.name = name;
        this.studyField = studyField;
        this.students = new ArrayList<>();
    }
    
    public void addStudent(Student student) {
        students.add(student);
    }
    
    public boolean graduateStudent(String email) {
        for (Student student : students) {
            if (student.getEmail().equals(email)) {
                student.setGraduated(true);
                return true;
            }
        }
        return false;
    }
    
    public boolean hasStudent(String email) {
        for (Student student : students) {
            if (student.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }
    
    public void displayEnrolledStudents() {
        System.out.println("Enrolled students in " + name + ":");
        for (Student student : students) {
            if (!student.isGraduated()) {
                System.out.println("  - " + student);
            }
        }
    }
    
    public void displayGraduates() {
        System.out.println("Graduates from " + name + ":");
        for (Student student : students) {
            if (student.isGraduated()) {
                System.out.println("  - " + student);
            }
        }
    }
    
    // Getters
    public String getName() { return name; }
    public StudyField getStudyField() { return studyField; }
}
