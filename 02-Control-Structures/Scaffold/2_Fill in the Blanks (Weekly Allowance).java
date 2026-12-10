import java.util.Scanner;

    public class FANDIALAN{
        public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final int SCHOOLDAYS = 5;
        String name = input.nextLine();
        double weekly = input.nextDouble();
        
        double daily = weekly / SCHOOLDAYS ;
        
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
        
        input.close();
        
        }
    }