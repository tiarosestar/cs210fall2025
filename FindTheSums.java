public class FindTheSums {

    // returns a String that is a neat representation of the values in 2D array a
    public static String arrayToString(int[][] a){
        String array = "";
        // adds each element in the 2D array to the String
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[0].length; j++){
                array += a[i][j];
                // adds a space after each integer excluding the last integer in the row
                if(j != a[0].length-1){
                    array += " ";
                }
            }
            // adds a new line after each row of integers excluding the last row in the array
            if(i != a.length-1){
                array += "\n";
            }
        }
        return array;

    }
    
    // returns output array b reflecting all sequences of elements in each row of array a
    // that add up to sumToFind
    public static int[][] horizontalSums(int[][] a, int sumToFind){
        // creates a 2D array of integers with the same size as a
        int[][] b = new int[a.length][a[0].length];
        // iterates over each row of the array
        for(int i = 0; i < a.length; i++){
            // every possible sequence of integers is checked to see if they equal the sum
            // for loop tracks that every integer in each row becomes the start of a new sequence
            for(int start = 0; start < a[0].length; start++){
                // sum is reset to 0 for each row
                int sum = 0;
                // for loop tracks that every possible sequence beginning with the current element at start
                // in each row is added up to get the sum
                for(int end = start; end < a[0].length; end++){
                    sum += a[i][end];
                    // if target sum is found the corresponding sequence of elements is copied into b
                    if(sum == sumToFind){
                        for(int j = start; j <= end; j++){
                            b[i][j] = a[i][j];
                        }
                    // if target sum is not found the corresponding values in b default to 0
                    } else if(sum > sumToFind){
                        break; 
                    }
                }
            }
        }
        return b;
    }

    // returns output array b reflecting all sequences of elements in each column of array a
    // that add up to sumToFind
    public static int[][] verticalSums(int[][] a, int sumToFind){
        // creates a 2D array of integers with the same size as a
        int[][] b = new int[a.length][a[0].length];
        // iterates over each column of the array
        for(int i = 0; i < a[0].length; i++){
            // every possible sequence of integers is checked to see if they equal the sum
            // for loop tracks that every integer in each column becomes the start of a new sequence
            for(int start = 0; start < a.length; start++){
                // sum is reset to 0 for each column
                int sum = 0;
                // for loop tracks that every possible sequence beginning with the current element at start
                // in each column is added up to get the sum
                for(int end = start; end < a.length; end++){
                    sum += a[end][i];
                    // if target sum is found the corresponding sequence of elements is copied into b
                    if(sum == sumToFind){
                        for(int j = start; j <= end; j++){
                            b[j][i] = a[j][i];
                        }
                    // if target sum is not found the corresponding values in b default to 0
                    } else if (sum > sumToFind){
                        break; 
                    }
                }
            }
        }
        return b;
    }

}