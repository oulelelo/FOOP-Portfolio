import java.util.Scanner;

public class FANDIALAN{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double LOWEST_NORMAL = 18.5;
        double OVERWEIGHT = 25.0;
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double heightcm = input.nextDouble();
        
        double heightm = heightcm / 100;
        double bmi = weight / (heightm * heightm);
        boolean is_normal = (bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT);
        
        System.out.printf("Name: %s%n", name); 
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightm);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %s%n", is_normal);
    }
}