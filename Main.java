import java.util.*;

public class Main {
    private static List<Faculty> faculties = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=== Simple Student Management ===");
        
        // ??????? ???????? ?????????
        Faculty fcim = new Faculty("FCIM", StudyField.SOFTWARE_ENGINEERING);
        faculties.add(fcim);
        
        // ????????? ???????? ?????????
        fcim.addStudent(new Student("Ion", "Popescu", "ion@mail.com"));
        fcim.addStudent(new Student("Maria", "Ionescu", "maria@mail.com"));
        
        while (true) {
            System.out.println("\n1. Faculty operations");
            System.out.println("2. General operations"); 
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // ??????? ??????
            
            switch (choice) {
                case 1: facultyOperations(); break;
                case 2: generalOperations(); break;
                case 0: 
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void facultyOperations() {
        Faculty faculty = faculties.get(0); // ????? ?????? ?????????
        
        System.out.println("\n--- Faculty: " + faculty.getName() + " ---");
        System.out.println("1. Create student");
        System.out.println("2. Graduate student");
        System.out.println("3. Show enrolled students");
        System.out.println("4. Show graduates");
        System.out.println("5. Check student");
        System.out.print("Choose: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                System.out.print("First name: ");
                String firstName = scanner.nextLine();
                System.out.print("Last name: ");
                String lastName = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                
                faculty.addStudent(new Student(firstName, lastName, email));
                System.out.println("Student created!");
                break;
                
            case 2:
                System.out.print("Student email to graduate: ");
                String gradEmail = scanner.nextLine();
                if (faculty.graduateStudent(gradEmail)) {
                    System.out.println("Student graduated!");
                } else {
                    System.out.println("Student not found!");
                }
                break;
                
            case 3:
                faculty.displayEnrolledStudents();
                break;
                
            case 4:
                faculty.displayGraduates();
                break;
                
            case 5:
                System.out.print("Student email to check: ");
                String checkEmail = scanner.nextLine();
                if (faculty.hasStudent(checkEmail)) {
                    System.out.println("Student belongs to faculty!");
                } else {
                    System.out.println("Student NOT found!");
                }
                break;
        }
    }
    
    private static void generalOperations() {
        System.out.println("\n--- General Operations ---");
        System.out.println("1. Create faculty");
        System.out.println("2. Find student faculty");
        System.out.println("3. Show all faculties");
        System.out.print("Choose: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                System.out.print("Faculty name: ");
                String name = scanner.nextLine();
                System.out.print("Field (1-SOFTWARE, 2-MECHANICAL): ");
                int fieldChoice = scanner.nextInt();
                
                StudyField field = (fieldChoice == 1) ? 
                    StudyField.SOFTWARE_ENGINEERING : StudyField.MECHANICAL_ENGINEERING;
                
                faculties.add(new Faculty(name, field));
                System.out.println("Faculty created!");
                break;
                
            case 2:
                System.out.print("Student email to find: ");
                String email = scanner.nextLine();
                
                for (Faculty faculty : faculties) {
                    if (faculty.hasStudent(email)) {
                        System.out.println("Student found in: " + faculty.getName());
                        return;
                    }
                }
                System.out.println("Student not found!");
                break;
                
            case 3:
                System.out.println("All faculties:");
                for (Faculty faculty : faculties) {
                    System.out.println(" - " + faculty.getName() + " (" + faculty.getStudyField() + ")");
                }
                break;
        }
    }
}
