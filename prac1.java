import java.util.Scanner;
public class prac1{
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //get numbers of rows
        System.out.println("Enter rows:");
        int rows=sc.nextInt();
        //get number number of columns
        System.out.println("Enter columns:");
        int columns=sc.nextInt();
        //create 2D array
        int[][] arr=new int[rows][columns];
        //get array elements
        System.out.println("Enter array elements:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr[i][j]=sc.nextInt();
            }
        }
            for(int i=0;i<rows;i++){
                for(int j=0;j<columns;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();

            }
            

        }

    }
