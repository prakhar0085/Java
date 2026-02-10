public class Statickeyword {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.schoolName = "jvm";

        Student s2 = new Student();
        System.out.println(s2.schoolName);

        Student s3 = new Student();

    }
    
}

class Student {


    //static function
    static int returnPercentage(int math , int phy , int chem){
        return (math + phy + chem);
    }


    String name;
    int roll;

    static String schoolName;

    void setName(String name){
        this.name = name;
    }

    String getName(){
        return this.name;
    }
}
