import java.util.Scanner;
public class Opeators {
    public static void main(String args[]){
        try (//arthimetic operators
                // +,-,*,/,%
        Scanner obj = new Scanner(System.in)) {
            System.out.println("Enter the two numbers:");
            int num1 = obj.nextInt();
            int num2 = obj.nextInt();
            // ++
            int sum,sub,div,mul,mod;
            sum = num1 + num2;
            sub = num1 - num2;
            div = num1 / num2;
            mul = num1 * num2;
            mod = num1 % num2;

            System.out.println("The sum of two numbers " + num1 + " and " + num2 +" is " + sum);
            System.out.println("The sub of two numbers " + num1 + " and " + num2 +" is " + sub);
            System.out.println("The div of two numbers " + num1 + " and " + num2 +" is " + div);
            System.out.println("The mul of two numbers " + num1 + " and " + num2 +" is " + mul );
            System.out.println("The mod of two numbers " + num1 + " and " + num2 +" is " + mod);
        }
    }
    
}
