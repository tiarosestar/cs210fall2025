// Tianna Balkam 
// 9/16/25 
// Create and display one-dimensional arrays with x and y values computed through user input
import java.util.Scanner;

public class StarGraph {
    public static void main(String[] args){
        // take user input to determine the size of the array, a minimum value of x, 
        // and an increment for x (minimum value and increment must be positive)
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the number of x values to process: ");
        int array_size = input.nextInt();
        if(array_size <= 0){
            System.out.print("The number of x values must be an integer greater than 0.");
            System.exit(0);
        }
        System.out.print("Enter a minimum value for x: ");
        double x_min = input.nextDouble();
        System.out.print("Enter the amount to increment x: ");
        double increment = input.nextDouble();
        if(increment <= 0){
            System.out.print("The increment must be a decimal number greater than 0.");
            System.exit(0);
        }
        System.out.println();
        System.out.println("Values");

        // create an array of x-values based on user input and an array of y-values
        // calculated using the x-values
        double[] x_array = new double[array_size];
        double[] y_array = new double[array_size];
        for(int i = 0; i < array_size; i++){
            x_array[i] = x_min + (increment * i);
            y_array[i] = 20.0 * Math.abs(Math.sin(x_array[i]));
            // print the values of x and y stored in the arrays as pairs (rounded to 3 decimal places)
            System.out.printf("x: %.3f, y: %.3f%n", x_array[i], y_array[i]);
        }

        input.close();
    }
}