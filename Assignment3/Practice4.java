
import java.util.Scanner;

public class Practice4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] arr = new double[10];
        double total = 0.0;
        int index = 0;

        // Taking input
        while(true){

            System.out.print("Enter a number: ");
            double number = sc.nextDouble();

            if(number <= 0){
                break;
            }

            if(index == 10){
                break;
            }

            arr[index] = number;
            index++;
        }

        // Displaying numbers and calculating total
        System.out.println("Entered numbers:");

        for(int i = 0; i < index; i++){
            System.out.println(arr[i]);
            total = total + arr[i];
        }

        System.out.println("Total sum = " + total);

        sc.close();
    }
}
