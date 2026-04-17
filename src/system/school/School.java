package system.school;

import java.util.Scanner;

import system.school.marks.Marks;
import system.school.student.Student;
import system.school.fee.FeeCheck;

public class School {
    public void manageStudent(String name,int age, String grade, String location,double math, double science, double english, int feeDecreased){

        Marks mark = new Marks();
        int scholarship = mark.checkMarks(math,science,english);
        if(scholarship == -1){
            System.out.print("Enter correct grade");
            return;
        }

        FeeCheck fee = new FeeCheck();
        int feeStudent = fee.processFee(grade,scholarship,feeDecreased);

        if(feeStudent == -1){
            System.out.print("Enter correct grade");
            return;
        }

        System.out.print(feeStudent);
        Student student = new Student(name,age,grade,location,"20 May 2027", feeStudent);

        int finalFee = student.getValue();


        System.out.print("your fee is" + finalFee);

    }


}



