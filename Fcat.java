import java.util.Scanner;
class Fcat{
public static void main(String args[]){
Scanner obj = new Scanner(System.in);
System.out.println("Enter the Factorial no:");
int Num =  obj.nextInt();
int factorial=1;
for(int i = 1;i <= Num; i++){
factorial = factorial*i;
}
System.out.println("Factorial No: " + Num + " is "+ factorial); 

}
}

