import java.util.Scanner;

public class Student extends Person {
    private int rollNo;
    private String course;
    private double marks;
    private char grade;

    public Student(){}

    public Student(int rollNo,String name,String course,double marks){
        super(name);
        this.rollNo=rollNo;
        this.course=course;
        this.marks=marks;
        calculateGrade();
    }

    public void inputDetails(Scanner sc){
        System.out.print("Enter Roll No: ");
        rollNo=Integer.parseInt(sc.nextLine());
        System.out.print("Enter Name: ");
        name=sc.nextLine();
        System.out.print("Enter Course: ");
        course=sc.nextLine();
        System.out.print("Enter Marks: ");
        marks=Double.parseDouble(sc.nextLine());
        calculateGrade();
    }

    public void calculateGrade(){
        if(marks>=90) grade='A';
        else if(marks>=75) grade='B';
        else if(marks>=60) grade='C';
        else grade='D';
    }

    public void displayDetails(){
        System.out.println("Roll No: "+rollNo);
        System.out.println("Name: "+name);
        System.out.println("Course: "+course);
        System.out.println("Marks: "+marks);
        System.out.println("Grade: "+grade);
        System.out.println();
    }
}
