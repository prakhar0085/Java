// public class Inheritance {
//     public static void main(String[] args) {
//         Fish shark = new Fish();
//         shark.eat();
        
//     }
    
// }


// //Base class
// class Animal{
//     String color;

//     void eat(){
//         System.out.println("eats");
//     }

//     void breathe(){
//         System.out.println("breathe");
//     }
// }


// //Derived class or subclass
// class Fish extends Animal{
//     int fins;

//     void swim(){
//         System.out.println("swim in water");
//     }

// }


//multi-level inheritance 
// public class Inheritance {
//     public static void main(String[] args) {
//         Dog dobby = new Dog();
//         dobby.eat();
//         dobby.legs = 4; 
//         System.out.println(dobby.legs);
        
//     }
    
// }


//Base class
// class Animal{
//     String color;

//     void eat(){
//         System.out.println("eats");
//     }

//     void breathe(){
//         System.out.println("breathe");
//     }
// }

// //Derived class

// class Mammal extends Animal{
//     int legs;
// }

// class Dog extends Mammal{
//     String breed;
// }





//Hierarchical Inheritance
public class Inheritance {
    public static void main(String[] args) {
        Bird bb = new Bird();
        bb.fly();
        // bb.swim();
        bb.eat();
        // bb.walk();
       
        
        
    }
    
}
class Animal{
    String color;

    void eat(){
        System.out.println("eats");
    }

    void breathe(){
        System.out.println("breathe");
    }
}

//Derived class

class Mammal extends Animal{
    void walk(){
        System.out.println("walk");
    }
}

class Fish extends Animal{
    void swim(){
        System.out.println("swim");
    }
}


class Bird extends Animal{
    void fly(){
        System.out.println("fly");
    }
}



// Hybrid inheritance




