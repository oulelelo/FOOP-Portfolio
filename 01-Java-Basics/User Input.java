import java.util.Scanner;

public class FANDIALAN{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
         double WW = .20;
         double PT = .50;
        final double EXAM = .30;
        final double PASSING = .75;
        final double EXAMSCORE = .100;
        
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter Written Work average: ");
        double ww = input.nextDouble();
        System.out.print("Enter Performance Task average: ");
        double pt = input.nextDouble();
        
        final double GBEFOREEXAM = (ww * 0.20) + (pt * 0.50);
        final double ESCORENEEDED = (75 - GBEFOREEXAM) / 0.30;
        final double PHIGHESTGRADE = (100 * 0.30) + GBEFOREEXAM;
        
        System.out.printf("%nName: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", GBEFOREEXAM);
        System.out.printf("Exam Score Needed: %.2f%n", ESCORENEEDED);
        System.out.printf("Highest Possible Grade: %.2f%n", PHIGHESTGRADE);
        
    }
}