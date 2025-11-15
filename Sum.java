import java.util.Scanner;
public class Sum{
public static void main(String args[]){
Scanner obj = new Scanner(System.in);
System.out.println("Enter the Range value:");
int N = obj.nextInt();
int sum = 0;
for(int i = 0;i<=N;i++){
sum = sum + i;
}
System.out.println("The sum of vaules are:");
System.out.println(sum);

}
}