package system.school.fee;

import system.school.student.Student;

public class FeeCheck {

    public int processFee(String grade, int scholorship){

        int baseFee;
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

        int finalValue = baseFee -(baseFee * scholorship / 100);

        return finalValue;
    }


}