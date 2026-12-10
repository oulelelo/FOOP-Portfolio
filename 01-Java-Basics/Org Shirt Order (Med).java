import java.util.Scanner;

    public class FANDIALAN{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            final double PRICE = 285.00;
            int amount = input.nextInt();
            input.nextLine();
            String name = input.nextLine();
            char size = input.next().charAt(0);
            double paid = input.nextDouble();
            
            int pack = amount / 5;
            int loose = amount % 5;
            double total = amount * PRICE;
            double balance = total - paid;
            int perPaid = (int) (paid / total * 100);
            boolean fullyPaid = paid>= total;
          
            
            System.out.printf("Buyer: %s%n", name);
            System.out.printf("Size: %c%n", size);
            System.out.printf("Shirts: %d%n", amount);
            System.out.printf("Packs of 5: %d%n", pack);
            System.out.printf("Loose Shirts: %d%n", loose);
            System.out.printf("Total Cost: P%.2f%n", total);
            System.out.printf("Amount Paid: P%.2f%n", paid);
            System.out.printf("Balance: P%.2f%n", balance);
            System.out.printf("Percent Paid: %d%%%n", perPaid);
            System.out.printf("Fully Paid: %b", fullyPaid);
        }
    }