package lab3;

// 1. field attribute (Private)
public class Student {
    private String name;
    private double score;

    // 2. constrctor
    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    // 3. Method: Calculate grade
    public String calculateGrade() {
        if (score >= 80)
            return "A";
        if (score >= 70)
            return "A";
        if (score >= 60)
            return "A";
        if (score >= 50)
            return "A";
        return "F";
    }

    // 4. Method Display student information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
    }
}
