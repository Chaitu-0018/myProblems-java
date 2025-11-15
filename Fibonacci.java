import java.util.Scanner;
public class Fibonacci {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        int f0 = 0, f1 =1;
        System.out.print("enter the range:");
        byte n = obj.nextByte();
        System.out.println("Fibonacci series:");
        //System.out.println(f0);
        //System.out.println(f1);
        for(int i = 1;i<=n; ++i){
            System.out.print(" " + f0);
            int fn = f0 + f1;
            f0 = f1;
            f1 = fn;
            //System.out.print(fn);

        }
        
    }
}
