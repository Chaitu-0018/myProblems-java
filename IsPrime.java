import java.util.Scanner;
public class IsPrime {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter an number to check: ");
        int num = obj.nextInt();
        int count = 0;
	if(num == 1){
	    System.out.println("The given number is prime number " + num);
	}
	else{
        for(int i = 1; i<=num; i++){
            if(num % i == 0){
                count += 1;
            }

        }
        if(count == 2){
            System.out.println("The given number is an prime number "+ num );

        }
        else{
            System.out.println("The given number is not an prime number " + num);
        }
	}
    }
}
