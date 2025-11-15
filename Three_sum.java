import java.util.Scanner;
public class Three_sum {
    public static void main(String args[]){
        int num1,num2,num3,sum;
        
       try (Scanner obj = new Scanner(System.in)) {

           num1 = obj.nextInt();
           num2 = obj.nextInt();
           num3 = obj.nextInt();
       }
        sum = num1 + num2 + num3;
        System.out.print("Sum of Three numbers are " + sum);
        
    }
}
