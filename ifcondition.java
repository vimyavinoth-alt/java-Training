import java.util.Scanner;
public class ifcondition{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your mark:");
        int mark=sc.nextInt();
        if(mark>=90){
            System.out.println("you are excellent");
        } else{
            System.out.println("you are not excellent");
        }
        sc.close();

    }
}
