import java.util.Scanner;

    public class FANDIALAN{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            final double minimumFARE = 13.00;
            final double discount = 0.20;
            char type = input.next().charAt(0);
            double fare;
            
            if (type == 'S') {
                System.out.println("Passenger: Student");
                fare = minimumFARE - minimumFARE * discount;
            } else if (type == 'C') {
                System.out.println("Passenger: Senior Citizen");
                fare = minimumFARE - minimumFARE * discount;
            } else if (type == 'P') {
                System.out.println("Passenger: PWD");
                fare = minimumFARE - minimumFARE * discount;
            } else {
                System.out.println("Passenger: Regular");
                fare = minimumFARE;
            }
            
            System.out.printf("Fare: P%.2f%n", fare);
            input.close();
        } 
    }