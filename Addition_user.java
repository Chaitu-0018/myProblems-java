import java.util.Scanner;
public class Addition_user {
    public static void main(String args[]){
        int num1,num2,sum;
        try (Scanner obj = new Scanner(System.in)) {
            num1 = obj.nextInt();
            num2 =  obj.nextInt();
        }
        sum = num1 + num2;
        System.out.print("The sum of the two numbers" + num1 + " and"+ num2 + "is:" + sum);
        
    }


}
