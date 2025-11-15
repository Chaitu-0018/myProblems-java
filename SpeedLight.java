import java.util.Scanner;
public class SpeedLight {
    public static void main(String args[]){
        Scanner obj = new Scanner(System.in);
        long lightSpeed = 300000000;
        System.out.print("Enter number of days: ");
        long days = obj.nextLong();
        long seconds = days * 24 * 60 * 60;
        long distance = lightSpeed*seconds;
        System.out.print("The light travels in " + days + " is " + distance + " in Km");
        obj.close();
    }
    
}
