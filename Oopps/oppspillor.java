// public class oppspillor {
//     public static void main(String[] args) {
//           Student s1 = new Student();
//           Student s2 = new Student("Prakhar");
//           Student s3 = new Student(123);

//           // this phenomenon is called constructor overloading
       
//     }
    
// }

// // constructor
// class Student{
//     String name;
//     int roll;

//     Student(){   // non paramaterized constructor
//         // constructor
//         System.out.println("construcotr is called");
//     }
     
//      Student(String name){  // paramaterized constructor
//          this.name = name;

//      }

//      Student(int roll){
//         this.roll = roll;
//      }
// }




// copy constructor 
// public class oppspillor {
//     public static void main(String[] args) {
//         Student s1 = new Student();
//         s1.name = "Prakhar";
//         s1.roll = 1234;
//         s1.password = "abcd";
//         s1.marks[0] = 100;
//         s1.marks[1] = 90;
//         s1.marks[2] = 80;

//         Student s2 = new Student(s1);
//         s2.password = "xzz";
//         s1.marks[2] = 100;
        
//         for(int i = 0 ; i<3 ; i++){
//             System.out.println(s2.marks[i]);
//         }
          

         
//     }
    
// }

// // constructor
// class Student{
//     String name;
//     int roll;
//     String password;
//     int marks[];


//     // copy constructor
//     Student(Student s1){
//         marks = new int[3];
//         this.name = s1.name;
//         this.roll = s1.roll;
//         this.marks = s1.marks;
       
//     }

//     Student(){   
//         // constructor
//         marks = new int[3];
//         System.out.println("construcotr is called");
//     }
     
//      Student(String name){ 
//         marks = new int[3]; 
//          this.name = name;

//      }

//      Student(int roll){
//         marks = new int[3];
//         this.roll = roll;
//      }
// }




// shallow & deep copy
public class oppspillor {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Prakhar";
        s1.roll = 1234;
        s1.password = "abcd";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        Student s2 = new Student(s1); // copy constructor
        s2.password = "xzz";
        s1.marks[2] = 100;
        
        for(int i = 0 ; i<3 ; i++){
            System.out.println(s2.marks[i]);
        }
          

         
    }
    
}

// constructor
class Student{
    String name;
    int roll;
    String password;
    int marks[];


    // shallow copy constructor
    // Student(Student s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;
       
    // }

    // deep copy constructor
    Student(Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        
        for(int i = 0 ; i<3 ; i++){
            this.marks[i] = s1.marks[i];
        }

    }

    Student(){   
        // constructor
        marks = new int[3];
        System.out.println("construcotr is called");
    }
     
     Student(String name){ 
        marks = new int[3]; 
         this.name = name;

     }

     Student(int roll){
        marks = new int[3];
        this.roll = roll;
     }
}




