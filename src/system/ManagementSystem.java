package system;

import system.school.School;

import java.util.Scanner;

public class ManagementSystem {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Full Name : ");
        String name = sc.nextLine();

        System.out.print("Enter your age");
        int age =sc.nextInt();
        sc.nextLine();

        System.out.print("Which grade do you study");
        String grade = sc.nextLine();

        System.out.print("Enter you location");
        String location = sc.nextLine();

        System.out.print("Score:");
        System.out.print("Math");
        double math = sc.nextDouble();

        System.out.print("Science");
        double science = sc.nextDouble();

        System.out.print("English");
        double english = sc.nextDouble();





        School school = new School();
        school.manageStudent(name,age,grade,location,math,science,english);

    }
}

