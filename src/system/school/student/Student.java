package system.school.student;

public class Student {

        String fullName;
        int age;
        String grade;
        String location;
        String expiryDate;
        int fee;

        public Student(String fullName,int age, String grade, String location, String expiryDate,int fee){
            this.fullName = fullName;
            this.age = age;
            this.grade = grade;
            this.location = location;
            this.expiryDate = expiryDate;
            this.fee = fee;
        }

        public int getValue(){
            return fee;
        }

        public void setFee(){
            int value = fee;
            System.out.print(value);
        }


        public void returnFee(){
            System.out.print(fullName);
        }


}
