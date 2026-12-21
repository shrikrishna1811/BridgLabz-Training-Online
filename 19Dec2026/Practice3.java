public class Practice3 {
    public static void main(String[] args) {

        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        System.out.println("Row Averages:");

        for (int i = 0; i < 3; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            double avg = (double) total / 3;
            System.out.println("Student " + (i + 1) + " Avg: " + avg);
        }

        System.out.println("Column Averages:");

        for (int i = 0; i < 3; i++) {
            int total = 0;

            for (int j = 0; j < 3; j++) {
                total = total + marks[j][i];
            }

            double avg = (double) total / 3;
            System.out.println("Subject " + (i + 1) + " Avg: " + avg);
        }
    }
}