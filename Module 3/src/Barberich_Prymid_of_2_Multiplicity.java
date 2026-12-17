import java.util.Scanner;

public class Barberich_Prymid_of_2_Multiplicity {

    //-- Building a code that execute a function repetitively by a multiplier of 2 and forms a pyramid with an @ at the
    // end

    public static void PowerPyramid(int n){
        // Creating the Power Pyramid using the 2^n function
        for (int i = 0; i <= n; i++){

            for (int space =0; space < n - i; space++){
                System.out.print("     "); //5 spaces to help with structure and visibility
            }

            // Looping the function from 2^0 to 2^i
            long value = 1;
            for (int j = 0; j <= i; j++){ //program starts at 2^0
                System.out.printf("%5d", value);//giving the numbers more room for better visibility
                if (j < i){
                    //Multiplying each value by 2
                    value *= 2;
                }
            }

            //Creating the reversing loop using a 2^(i-1) function replicating above but in reverse
            for (int j = i - 1; j >= 0; j--){
                // Dividing each value by 2
                value /= 2;
                System.out.printf("%5d", value);
            }

            //Final loop for the @ symbol at the end of each line
            for(int space = 0; space < n - i; space++){
                System.out.print("     ");
            }

            //Printing the @
            System.out.println(" @");
        }
    }

    public static void greetUser(String name){
        System.out.println("Hello Welcome to the 2^n Program");
        System.out.println("Please enter the nth power to build the Pyramid.");
    }

    public static void main(String[] args) {

        greetUser("User");

        Scanner input = new Scanner(System.in);
        System.out.println("n= ");

        int n = input.nextInt();

        if (n < 0){
            System.out.println("Please enter a positive integer (0 or greater).");
        }
        else{
            PowerPyramid(n);
        }

        input.close();
    }
    }