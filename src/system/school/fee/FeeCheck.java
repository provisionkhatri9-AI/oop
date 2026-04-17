package system.school.fee;

import system.school.student.Student;

public class FeeCheck {

    public int processFee(String grade, int scholarship, double feeDecreased){

        double baseFee;



        switch (grade.toLowerCase()){
            case "nursery" :
                baseFee = 100;
                break;
            case "lkg" :
                baseFee = 200;
                break;
            case "ukg" :
                baseFee = 300;
                break;
            case "1" :
                baseFee = 400;
                break;
            case "2" :
                baseFee = 500;
                break;
            default : return -1;
        }



        double finalValue = baseFee -(baseFee * scholarship / 100) - feeDecreased;


        return (int)finalValue;
    }


}