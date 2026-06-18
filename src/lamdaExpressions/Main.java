package lamdaExpressions;

import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@FunctionalInterface
interface ScholarshipChecker {
    boolean check(double fee);
}

@FunctionalInterface
interface StudentCategorizer {
    String categorize(double fee);
}

class Student {
    private String id;
    private String name;
    private String courseName;
    private double courseFee;

    public Student(String id, String name, String courseName, double courseFee) {
        this.id = id;
        this.name = name;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCourseName() { return courseName; }
    public double getCourseFee() { return courseFee; }

    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Course: " + courseName + " | Fee: " + courseFee;
    }
}

public class Main {
    private static int idCounter = 101;

    public static void main(String[] args) {
        
        Supplier<String> idGenerator = () -> "ENR" + idCounter++;

        List<Student> students = new ArrayList<>();
        students.add(new Student(idGenerator.get(), "Ravi", "Java Full Stack", 35000));
        students.add(new Student(idGenerator.get(), "Priya", "Python Data Science", 25000));
        students.add(new Student(idGenerator.get(), "Amit", "Java Full Stack", 15000));
        students.add(new Student(idGenerator.get(), "Sneha", "UI/UX Design", 45000));

        ScholarshipChecker scholarshipChecker = fee -> fee > 30000;
        StudentCategorizer categorizer = fee -> {
            if (fee <= 20000) return "Beginner";
            else if (fee <= 40000) return "Intermediate";
            else return "Advanced";
        };

        Predicate<Student> isJavaStudent = s -> s.getCourseName().equalsIgnoreCase("Java Full Stack");
        Function<String, String> nameFormatter = name -> "Mr./Ms. " + name;
        Function<Double, Double> bonusCalculator = fee -> fee * 0.10;
        Consumer<Student> welcomeMessage = s -> System.out.println("Welcome to the course, " + s.getName() + "!");
        Consumer<Student> certificateNotification = s -> System.out.println("Notification: Certification issued for " + s.getName());

        System.out.println("--- Processing All Enrolled Students ---");
        for (Student s : students) {
            s.setName(nameFormatter.apply(s.getName()));
            welcomeMessage.accept(s);
            System.out.println(s);
            System.out.println("Category: " + categorizer.categorize(s.getCourseFee()));
            System.out.println("Learning Bonus: " + bonusCalculator.apply(s.getCourseFee()));
            
            if (scholarshipChecker.check(s.getCourseFee())) {
                System.out.println("Status: Eligible for Scholarship Review");
            }
            
            certificateNotification.accept(s);
            System.out.println();
        }

        System.out.println("--- Java Full Stack Students Only ---");
        for (Student s : students) {
            if (isJavaStudent.test(s)) {
                System.out.println(s);
            }
        }
    }
}
