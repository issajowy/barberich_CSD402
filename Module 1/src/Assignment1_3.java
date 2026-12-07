import java.util.Scanner;

public class Assignment1_3 {

        /**
         * q = watermass * (finaltemp - initialtemp) * 4184
         * watermass = kg (1 liter of water = 1 kg)
         * final and initial temp = celsius
         * q = joules
         */
        public static void main(String[] args) {
            double waterMass;
            double initialTemp;
            double finalTemp;
            double EnergyRequired;

            Scanner input = new Scanner(System.in);

            System.out.print("Enter water mass in kg:");
            waterMass = input.nextDouble();
            System.out.print("\nEnter the Initial Temperature in Celsius:");
            initialTemp = input.nextDouble();
            System.out.print("\nEnter the Final Temperature in Celsius:");
            finalTemp = input.nextDouble();

            EnergyRequired = waterMass * (finalTemp - initialTemp) * 4184;


            System.out.print("\nThe amount of energy require to heat the water is " + EnergyRequired + "Joules.");
        }
}

