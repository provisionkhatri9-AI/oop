class ElephantCl {

    String name;
    String species;
    Head head;
    int weight;
    int speed;

    public ElephantCl(String name, String species, int headSize, int eyeSize, int eyeCount, int weight, int speed){

        this.name = name;
        this.species = species;
        this.head = new Head(headSize,eyeSize,eyeCount);
        this.weight = weight;
        this.speed = speed;

    }

    class Head{
        int size ;
        Eye eye;

        class Eye{
            int eyeSize;
            int eyeCount;

            public Eye(int eyeSize, int eyeCount){
                this.eyeSize = eyeSize;
                this.eyeCount = eyeCount;
            }

        }

        public Head(int size, int eyeSize, int eyeCount){
            this.size=size;
            this.eye = new Eye(eyeSize, eyeCount);

        }


        public void shakeHead(){
            System.out.print("Shaking Head");
        }


    }





}

public class Elephant{
    public static void main(String[] args){
        ElephantCl elephant = new ElephantCl("Rambo", "jumbo",52,100,50,23,2);
        System.out.println(elephant.name);
        System.out.println(elephant.head.size);
        System.out.println(elephant.speed + "km/h");
        elephant.head.shakeHead();
        System.out.print(elephant.head.eye.eyeSize);

    }
}