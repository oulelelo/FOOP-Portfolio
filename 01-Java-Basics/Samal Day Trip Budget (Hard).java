import java.util.Scanner;

    public class FANDIALAN{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            final double BOAT = 30.00;
            final double ENTRANCE = 150.00;
            final double COTTAGE = 1500.00;
            final int TIME = 60;
            String name = input.nextLine();
            int amount = input.nextInt();
            int time = input.nextInt();
            double budget = input.nextDouble();
            
            double fare = BOAT * amount * 2;
            double fee = ENTRANCE * amount;
            double total = fare + fee + COTTAGE;
            double person = total / amount;
            int hr = time / TIME;
            int min = time % TIME;
            boolean within = person <= budget;
            
            System.out.printf("Day Trip to \"Island Garden City of Samal\"%n");
            System.out.printf("Leader: %s%n", name);
            System.out.printf("Group Size: %d%n", amount);
            System.out.printf("%14s%12s%n", "Item", "Amount (P)");
            System.out.printf("%14s%12.2f%n", "Boat Fare", fare);
            System.out.printf("%14s%12.2f%n", "Entrance Fee", fee);
            System.out.printf("%14s%12.2f%n", "Cottage", COTTAGE);
            System.out.printf("%14s%12.2f%n", "Total", total);
            System.out.printf("%14s%12.2f%n", "Per Person", person);
            System.out.printf("Travel Time: %d hr %d min%n", hr, min);
            System.out.printf("Within Budget: %b", within);
        }
    }