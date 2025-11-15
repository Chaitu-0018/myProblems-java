import java.util.Scanner;

public class EvenOddWhile{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter an number range: ");
        int n = obj.nextInt();
        int i = 0;
        System.out.print("even numbers are ");
        while(i <= n){
           if(i % 2 == 0){
               System.out.print(" " + i);
           }
           i++;
        }
        System.out.println();
        System.out.print("odd numbers are ");
        int k = 0;
        while(k<=n){
            if(k % 2 != 0){
                System.out.print(k);
            }
            k++;
        }
    }
}