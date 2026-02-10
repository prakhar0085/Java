

public class Abstraction {
    public static void main(String[] args) {
        // Horse h = new Horse();
        // h.eat();
        // h.walk();

        // System.out.println(h.color);

        // Animal a = new Animal(); //can not create object abstract class

        
        //Animal -> Horse -> Mustang;
        Mustang myHorse = new Mustang();



        
    }
    
}

abstract class Animal{
    String color;

    Animal(){    // constructor
        System.out.println("Animal constructor called");
        
    }

    void eat(){
        System.out.println("eats");
    }

    abstract void walk();  //idea no implementaion
}

class Horse extends Animal{

    Horse(){    // constructor
        System.out.println("Horse constructor called");
    }

    void changeColor(){
        color = "dark brown";
    }
    void walk(){
        System.out.println("walks on 4 legs");

    }

}

class Mustang extends Horse{
    Mustang(){    // constructor
        System.out.println("Mustang constructor called");
    }

}

class Chicken extends Animal{

    void changeColor(){
        color = "yellow";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}
