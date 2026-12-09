import java.util.Scanner;
public class number{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number:");
        int mark=sc.nextInt();
        String result=(mark%2==0)? "even":"odd";
        System.out.println(result);
        sc.close();
    }
}    
