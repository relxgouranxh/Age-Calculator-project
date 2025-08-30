import java.util.Scanner;
import java.time.LocalDate;

public class project3 {
    public static void agecalculator() {
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter your birth year ");
        int birthyr=sc.nextInt();
        int currentyr=LocalDate.now().getYear();

        // cases
        if(birthyr>currentyr){
            System.out.println("Invalid year ! birth year is greater than current year ");
        }
        else{
            int age=currentyr-birthyr;
            System.out.println("You are "+age+" years old");
        }
    }
    public static void main(String[] args){
        agecalculator();
    }
}
