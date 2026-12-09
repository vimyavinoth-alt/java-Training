import java.util.Scanner;
public class coding{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your number:");
        int number=sc.nextInt();
        if(number>=0){
            System.out.println("positive");
        } else{
            System.out.println("negative");
        }
        sc.close();
    }
}
