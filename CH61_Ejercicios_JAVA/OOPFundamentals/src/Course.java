import java.util.ArrayList;

public class Course {

    String courseName;
    String professorName;
    int year;

    ArrayList<Student> students = new ArrayList<>();

    public Course(String courseName, String professorName, int year) {
        this.courseName = courseName;
        this.professorName = professorName;
        this.year = year;
    }

   
    public void enroll(Student student) {
        students.add(student);
    }

    // Array
    public void enroll(Student[] studentsArray) {
        for (Student s : studentsArray) {
            students.add(s);
        }
    }

    public void unEnroll(Student student) {
        if (students.contains(student)) {
            students.remove(student);
        }
    }

    public int countStudents() {
        return students.size();
    }

    public int bestGrade() {
        int best = 0;
        for (Student s : students) {
            if (s.grade > best) {
                best = s.grade;
            }
        }
        return best;
    }

    public void printStudents() {
        System.out.println("Students enrolled in " + courseName + ":");
        for (Student s : students) {
            s.printFullName();
        }
    }
}


