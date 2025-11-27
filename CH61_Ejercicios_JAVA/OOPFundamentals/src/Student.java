public class Student {

    String firstName;
    String lastName;
    int registration;
    int grade;
    int year;

    // Constructor 1: básico
    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = 0;
        this.year = 1;
    }

    // Constructor 2: con registro y año
    public Student(String firstName, String lastName, int registration, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registration = registration;
        this.year = year;
        this.grade = 0;
    }

    // Constructor 3: completo
    public Student(String firstName, String lastName, int registration, int grade, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.registration = registration;
        this.grade = grade;
        this.year = year;
    }

    public void printFullName() {
        System.out.println(firstName + " " + lastName);
    }

    public boolean isApproved() {
        return grade >= 60;
    }

    public int changeYearIfApproved() {
        if (grade >= 60) {
            year = year + 1;
            System.out.println("Congratulations!");
        }
        return year;
    }
}


