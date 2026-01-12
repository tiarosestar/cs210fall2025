import java.util.Scanner;

public class DrawingShapes {
    public static void main(String[] args){
        // takes user input to determine the shape and side length of the star drawing (side length must be greater than 1)
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a shape: r t h o p");
        String shape = input.nextLine();
        if(!(shape.equals("r")) && !(shape.equals("t")) && !(shape.equals("h")) 
        && !(shape.equals("o")) && !(shape.equals("p"))){
            System.out.println("Invalid shape");
            System.out.println("Goodbye!");
            System.exit(0);
        }
        System.out.println("Enter a length");
        int length = input.nextInt();
        if(length <= 1){
            System.out.println("Length must be greater than 1");
            System.out.println("Goodbye!");
            System.exit(0);
        }
        
        // draws a rectangle made of asterisks (given height is greater than 1)
        if(shape.equals("r")){
            System.out.println("Enter a height");
            int height = input.nextInt();
            if(height <= 1){
                System.out.println("Height must be greater than 1");
                System.out.println("Goodbye!");
                System.exit(0);
            }
            System.out.println("Below is a " + length + " by " + height + " rectangle of *");
            // number of rows determined by height and number of columns determined by length
            for(int i = 0; i < height; i++){
                for(int j = 0; j < length; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.print("\n");
        }
        
        // draws a triangle made of asterisks
        if(shape.equals("t")){
            System.out.println("Below is a triangle with two side lengths of " + length + " *");
            // outer for loop with number of rows represented by length
            for(int i = 0; i < length; i++){
                // inner for loop prints decreasing number of leading spaces
                for(int j = 0; j < length - i - 1; j++){
                    System.out.print(" ");
                }
                // inner for loop prints increasing number of asterisks 
                for(int k = 0; k < i * 2 + 1; k++){
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.print("\n");
        }
        
        // draws a hexagon made of asterisks
        if(shape.equals("h")){
            System.out.println("Below is a hexagon with side lengths of " + length + " *");
            // draws top half of hexagon
            for(int i = 0; i < length; i++){
                // inner for loop prints decreasing number of leading spaces
                for(int j = 0; j < length - i - 1; j++){
                    System.out.print(" ");
                }
                // inner for loop prints increasing number of asterisks
                for(int k = 0; k < i * 2 + length; k++){
                    System.out.print("*");
                }
                System.out.println();
            }

            // draws bottom half of hexagon by drawing the top half in reverse (with one less row)
            for(int i = length - 1; i > 0; i--){
                for(int j = 0; j < length - i; j++){
                    System.out.print(" ");
                }
                for(int k = 0; k < i * 2 + length - 2; k++){
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.print("\n");
        }

        // draws an octagon made of asterisks
        if(shape.equals("o")){
            System.out.println("Below is an octagon with side lengths of " + length + " *");
            // draws top half of octagon
            for(int i = 0; i < length; i++){
                // inner for loop prints decreasing number of leading spaces
                for(int j = 0; j < length - i - 1; j++){
                    System.out.print(" ");
                }
                // inner for loop prints increasing number of asterisks
                for(int k = 0; k < i * 2 + length; k++){
                    System.out.print("*");
                }
                System.out.println();
            }

            // draws middle section of octagon
            for(int i = 0; i < length - 1; i++){
                for(int j = 0; j < length * 3 - 2; j++){
                    System.out.print("*");
                }
                System.out.println();
            }

            // draws bottom half of octagon by drawing the top half in reverse (with one less row)
            for(int i = length - 1; i > 0; i--){
                for(int j = 0; j < length - i; j++){
                    System.out.print(" ");
                }
                for(int k = 0; k < i * 2 + length - 2; k++){
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.print("\n");
        }

        // draws a pentagon made of asterisks
        if(shape.equals("p")){
            System.out.println("Below is a pentagon with 4 side lengths of " + length + " *");
            // draws top half of pentagon (triangle)
            for(int i = 0; i < length; i++){
                // inner for loop prints decreasing number of leading spaces
                for(int j = 0; j < length - i - 1; j++){
                    System.out.print(" ");
                }
                // inner for loop prints increasing number of asterisks 
                for(int k = 0; k < i * 2 + 1; k++){
                    System.out.print("*");
                }   
                System.out.println();
            }
            // draws bottom half of pentagon (rectangle)
            for(int i = 0; i < length - 1; i++){
                for(int j = 0; j < length * 2 - 1; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
            System.out.print("\n");
        }

        input.close();
    }
}