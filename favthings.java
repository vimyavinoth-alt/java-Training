import java.util.Scanner;
public class favthings{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your fav food:");
        String food=sc.nextLine();
        System.out.println("Enter your fav color:");
        String color=sc.nextLine();
        System.out.println("Enter your fav number:");
        int number=sc.nextInt();
        System.out.println("Enter your cgpa:");
        double cgpa=sc.nextDouble();
        System.out.print(food);
        System.out.println(color);
        System.out.println(number);
        System.out.println(cgpa);
    }
}
