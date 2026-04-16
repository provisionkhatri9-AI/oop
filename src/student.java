class processStudent{

    String name;
    int age;
    String grade;
    int roll;

    public void studentInfo(){
        System.out.println(this.name);
        System.out.print(this.age);
    }
}

public class student{

    public void putInformation(){
        processStudent s1= new processStudent();
        s1.name = "Ram";
        s1.age = 21;
        s1.roll = 20;
        s1.studentInfo();
    }
}
