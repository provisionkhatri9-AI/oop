package Interface;

public class Interface {
    public static void main(String[] args){
    Walkable dog = new Dog();
    dog.eat();
    ((Dog)dog).sleep();

    }



}

interface Walkable{
            void walk();
            void eat();

}

class Dog implements Walkable{
    public void walk(){
        System.out.print("Walking");
    }

    public void eat(){
        System.out.print("Eating");
    }

    public void sleep(){
        System.out.print("Sleeping");
    }
}