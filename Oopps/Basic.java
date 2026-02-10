// public class Basic {
//     public static void main(String[] args) {
//         Pen p1 = new Pen();  // created pen obj p1
//         p1.setColor("blue");
//         System.out.println(p1.color);

//         p1.setTip(5);
//         System.out.println(p1.tip);

//         p1.color = "yellow";
//         System.out.println(p1.color);
        
//     }
    
// }

// class Pen{
//     //properties (blueprint)
//     String color;
//     int tip;

//     void setColor(String newColor){
//         color = newColor;
//     }

//     void setTip(int newTip){
//         tip = newTip;
//     }
// }



//Access modifier
// public class Basic {
//     public static void main(String[] args) {

//         BankAccount myAcc = new BankAccount();
//         myAcc.username = "Prakhar Tiwari";
//         // myAcc.password = "absdhudh";  // error 
//         myAcc.setPassword("absdewlk"); // we can change password but we can not access pass as it is a private member
              
//     }
    
// }

// class BankAccount{
//     public String username;
//     private String password;

//     public void setPassword(String pwd){
//         password = pwd;
//     }
// }




// Getter and setter
public class Basic {
    public static void main(String[] args) {
        Pen p1 = new Pen();  // created pen obj p1
        p1.setColor("blue");
        System.out.println(p1.getColor());

        p1.setTip(5);
        System.out.println(p1.getTip());

        
        
    }
    
}

class Pen{
    //properties (blueprint)
    private  String color;
    private int tip;

    String getColor(){
        return this.color;
    }

    int getTip(){
        return this.tip;
    }

    void setColor(String newColor){
        this.color = newColor;
    }

    void setTip(int Tip){
        this.tip = Tip;
    }
}

