import java.util.Scanner;
public class practice{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter purchase amount:");
        double amount=sc.nextDouble();
        System.out.println("enter membership type:");
        String membership=sc.next();
        if(amount>=5000){
            System.out.println("you are eligible for 20% discount:");
        }if(amount<=2000){
            System.out.println("you are eligible for 5% discount:");
        }else if (amount>2000 && amount<5000){
            System.out.println("you are premium memeber and you are eligible for 10% discount:");
        }else{
            System.out.println("you are not eligible for discount:");
            sc.close(); 

        }
    }
}
