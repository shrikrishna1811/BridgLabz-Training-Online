
import java.util.Scanner;

public class Practice6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] heights = new double[11];
        double sum = 0.0;
        double mean;

        // Taking input for 11 players
        for(int i = 0; i < heights.length; i++){
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = sc.nextDouble();
        }

        // Calculating sum of heights
        for(int i = 0; i < heights.length; i++){
            sum = sum + heights[i];
        }

        // Calculating mean
        mean = sum / 11;

        System.out.println("Mean height of the football team = " + mean);

        sc.close();
    }
}
