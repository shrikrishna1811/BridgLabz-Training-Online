
public class Practice5 {
    public static void main(String[] args) {

        int[] shelf = {10, 20, 30, 40, 50, 60};
        int k = 2;

        int n = shelf.length;

        k = k % n;

        int[] temp = new int[k];

        // Store first K elements
        for (int i = 0; i < k; i++) {
            temp[i] = shelf[i];
        }

        // Shift remaining elements to the left
        for (int i = 0; i < n - k; i++) {
            shelf[i] = shelf[i + k];
        }

        // Copy stored elements to the end
        for (int i = 0; i < k; i++) {
            shelf[n - k + i] = temp[i];
        }

        System.out.print("Updated Shelf: [");

        for (int i = 0; i < n; i++) {
            System.out.print(shelf[i]);

            if (i < n - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
