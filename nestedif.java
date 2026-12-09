import java.util.Scanner;
public class nestedif{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your age:");
        int age=sc.nextInt();
        if(age>=80){
            System.out.println("you are adult");
            if(age>=40){
                System.out.println("you are middle aged");
            }else{
                System.out.println("youu are young:");            }
        }
        sc.close();

    }

}
