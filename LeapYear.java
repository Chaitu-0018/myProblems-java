import java.util.Scanner;
public class LeapYear{
public static void main(String args[]){
System.out.print("Enter the year to check leap or not:");
try (Scanner obj = new Scanner(System.in)) {
    int year = obj.nextInt();
    
    if((year %4 == 0) && (year %100 !=0)){
    System.out.print("The given year is leap year.");
    }
    else if(year % 400 == 0){
    System.out.print("The given year is an leap year.");
    }
    else{
    System.out.print("The given year is not leap year");
    }
}
}
}


