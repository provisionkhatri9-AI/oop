package system.school.marks;

public class Marks {

    public int checkMarks(double math, double science,double english){

        if(math <0 || science <0 || english<0 ){
             System.out.print("write correct score");
             return -1;
        }
        else{
            return markFee(math,science,english);
        }

    }

    public int markFee(double math, double science, double english){



        double total = math + science + english;


        if(total >= 280) {
            return 100;
        } else if (total>= 240) {
            return 90;
        }else {
            return 0;
        }

    }
}
