
import java.util.Scanner;

public class Practice9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows, columns;

        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        columns = sc.nextInt();

        // Creating 2D array
        int[][] matrix = new int[rows][columns];

        // Taking matrix input
        System.out.println("Enter matrix elements:");

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        // Creating 1D array
        int[] array = new int[rows * columns];

        int index = 0;

        // Copying 2D array into 1D array
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                array[index] = matrix[i][j];
                index++;
            }
        }

        // Displaying 1D array
        System.out.println("Elements of 1D array:");

        for(int i = 0; i < array.length; i++){
            System.out.print(array[i] + " ");
        }

        sc.close();
    }
}
