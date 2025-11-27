public class Main {
    public static void main(String[] args) {

        //estudiantes
        Student student1 = new Student("Salvador", "Robles", 101, 85, 2);
        Student student2 = new Student("Belen", "Nava", 102, 72, 1);
        Student student3 = new Student("Karla", "Flores", 103, 55, 1);

        //curso
        Course javaCourse = new Course("Java Programming", "Prof. Martinez", 2025);

    
        javaCourse.enroll(student1);

   
        Student[] others = { student2, student3 };
        javaCourse.enroll(others);

      
        javaCourse.printStudents();

      
        System.out.println("Total Students: " + javaCourse.countStudents());

        
        System.out.println("Best Grade: " + javaCourse.bestGrade());

     
        System.out.println(student1.firstName + " now in year: " + student1.changeYearIfApproved());
        System.out.println(student3.firstName + " now in year: " + student3.changeYearIfApproved());
    }
}
