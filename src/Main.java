import java.util.Scanner;

public class Main {
    public static void main(String [] args){

        Scanner scn = new Scanner(System.in);

        String chose;
        double input = 0;
        double result = 0;
        boolean TryAgain = true;

        do{
            System.out.println("Welcome to weather converter");
            System.out.print("Choose what to proceed(C to F/or F to C): ");
            chose = scn.nextLine().toUpperCase();

            System.out.print("put a number u want to convert: ");
            input = scn.nextDouble();
            scn.nextLine();

            if(chose.equals("C")){
                System.out.println("Processing");
                result = (input * 1.8) + 32;
                System.out.printf("Your anwer is %.2f ", result);
            }
            else if(chose.equals("F")){
                System.out.println("Processing");
                result = (input - 32) * 5 / 9;
                System.out.printf("Your anwer is %.2f ", result);
            }
            else{
                System.out.println("Incorrect choice, fuck off");
            }

            System.out.print("\nwanna try again?(yes/no): ");
                    String answer = scn.nextLine();

                    if(answer.equals("yes")){
                        System.out.println("*****************");
                    }
                    else{
                        TryAgain = false;
                    }
        }while(TryAgain);
        System.out.println("Thanks for using my calc");
    }
}
