public class student {
    String name;
    //static method
    static void displayCollege(){
        System.out.println("NGP college");
    }
    //instance method
    void displayName(){
        System.out.println("student name:" + name);
    }
    public static void main(String[] args){
        //calling static method
        student.displayCollege();
        //create object
        student s1=new student();
        s1.name="ABC";
        s1.displayName();
        student s2=new student();
        s2.name="XYZ";
        s2.displayName();
        }
    }

