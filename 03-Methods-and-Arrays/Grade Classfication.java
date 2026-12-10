import java.util.Scanner;

    public class FANDIALAN{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            System.out.print("How many grades would you input?: ");
            int numberGrades = input.nextInt();
            int [] grade = new int [numberGrades];
            int pass = 0;
            int fail = 0;
            
                 
            for(int i = 0; i < numberGrades; i++){
               System.out.printf("Enter grade %d:  ", i+1);
               grade [i] = input.nextInt();
                   
            
                if (grade[i] >= 75){
                    pass++;
                } else {
                    fail++;
                }
               
            }
            
            System.out.println("Results: ");
            System.out.println("Pass: " + pass);
            System.out.println("Fail: " + fail);
            
        }
    }