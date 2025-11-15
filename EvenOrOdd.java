import java.util.Scanner;
public class EvenOrOdd{
    public static void main(String args[]){
        try (Scanner obj = new Scanner(System.in)) {
            System.out.println("Enter the number:");
            int N = obj.nextInt();
        
            System.out.println("Even Numbers are");
            for(int i = 0;i <= N; i++){
                if(i %2 == 0){
                    System.out.print(i + ","); 
                }
            }
            System.out.println(" ");
            System.out.println("Odd Numbers are");
            for(int j = 0;j <= N;j++){
                if(j % 2 !=0){
                    System.out.print(j + " ,");
                }
            }
            System.out.println(" ");
        }
    }
}
