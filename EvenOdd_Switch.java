import java.util.Scanner;
public class EvenOdd_Switch {
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the range number:");
        int N = obj.nextInt();
        System.out.println("Select Even Or Odd:\n 1.Even\n 2.Odd");
        int choice = obj.nextInt();
        switch(choice){
            case 1 ->{
            System.out.println(" Even Numbers");
            for(int i = 0; i <=N; i++){
                if(i % 2 == 0){
                    System.out.println(i);  
                }
            }
        }
            case 2 ->{
                System.out.println("Odd Numbers");
                for(int j = 0;j <= N; j++){
                    if(j %2 != 0){
                        System.out.println(j);
                    }
                }
            }
            default -> {
                System.out.print("Enter the correct input");

            }
        }
        obj.close();
    }
}
