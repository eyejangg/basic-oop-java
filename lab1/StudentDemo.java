// object 1
// Student = Class
// student1 = Object Name
// student2 = Object Name

package lab1;

public class StudentDemo {
    public static void main(String[] args) {
        // Object 1
        Student student1 = new Student();
        student1.name = "Alice";
        student1.score = 85;

        // Object 2
        Student student2 = new Student();
        student2.name = "Eye";
        student2.score = 70;

        String grade = student1.calculateGrade();
        System.out.println(student1.name + ": " + grade);

        String grade2 = student2.calculateGrade();
        System.out.println(student2.name + ": " + grade2);
    }
}
