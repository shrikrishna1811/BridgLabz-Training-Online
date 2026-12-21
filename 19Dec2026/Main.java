public class Main {
    public static void main(String[] args) {

        int[] arr = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int highest = arr[0];
        int peak = 1;
        double avg = 0;
        int count = 0;

        for (int i : arr) {
            total = total + i;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > highest) {
                highest = arr[i];
                peak = i + 1;
            }
        }

        avg = (double) total / arr.length;

        System.out.println("Total: " + total);
        System.out.println("Peak month: " + peak);
        System.out.println("Average: " + avg);

        for (int i : arr) {
            if (i > avg) {
                count = count + 1;
            }
        }

        System.out.println("Total months strictly greater than 6 month average: " + count);
    }
}