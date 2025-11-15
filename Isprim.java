import java.util.Scanner;
public class Isprim {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter an number to check: ");
        int num = obj.nextInt();
        int count = 0;
        if((num %2 == 0) && (num %3==0 )&& (num%5==0) && (num%7==0)){
            System.out.println("The given number is not an prime number "+ num );

        }
        else{
            System.out.println("The given number is  an prime number " + num);
        }
    }
}