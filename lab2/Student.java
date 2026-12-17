package lab2;

// Class Student
public class Student {

    // Attributes
    String name;
    double score;

    // Method 1 - grade
    String calculateGrade() {
        if (score >= 80) {
            return "A";
        } else if (score >= 70) {
            return "B";
        } else if (score >= 60) {
            return "C";
        } else if (score >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    // Method 2 - display info profile
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
    }
}
