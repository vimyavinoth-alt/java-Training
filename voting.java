import java.util.Scanner;
public class voting{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("you are eligible to vote");
            if (age>=50){
                System.out.println("you are senior citizen");
            }else{
                System.out.println("you are not senoir citizen");
            }
        }else{
            System.out.println("you are not eligible to vote");
        }        
            sc.close();
        

    }
}
