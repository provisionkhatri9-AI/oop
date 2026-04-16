public class Animal {
    public static void main(String[] args){

        AnimalBehaviour a = new Dog();
        a.maxSpeed();
        a.sound();

        Dog dog = new Dog();
        dog.eat();




        Shark shark = new Shark();
        shark.swim();
    }




}

abstract class AnimalBehaviour {

    public void sound(){};
    public abstract void  maxSpeed ();

    public abstract void  eat();

}

class Dog extends AnimalBehaviour{

    public void sound() {
        System.out.println("Bark");
    }

    public void walk(){
        System.out.println("Dog started walking");
    }
    @Override
    public void eat(){
        System.out.println("Dog is eating");
    }
    @Override
    public void maxSpeed(){
        System.out.println("59km/hr");
    }
}

class Shark extends AnimalBehaviour {
    public void swim(){
        System.out.println("Very Fast");
    }

    @Override
    public void eat(){
        System.out.println("Shark is eating");
    }
    @Override
    public void maxSpeed(){
        System.out.println("70km/hr");
    }
}



