public class Practice2 {
    public static void main(String[] args) {

        int[] arr = {4, 6, 5, 9, 7, 11};

        int skipped = -1;
        int spike = -1;

        for (int i : arr) {
            if (i < -10) {
                skipped = i;
                System.out.println("Skipped glitch: " + skipped);
            }
        }

        for (int i : arr) {
            if (i >= 8) {
                spike = i;
                System.out.println("Spike: " + spike);
                break;
            }
        }
    }
}