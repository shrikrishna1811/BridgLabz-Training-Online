public class Practice43 {
    public static void main(String[] args) {

        // Step 1: Get command-line arguments
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Step 2: Calculate y0
        int y0 = y - (14 - m) / 12;

        // Step 3: Calculate x
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Step 4: Calculate m0
        int m0 = m + 12 * ((14 - m) / 12) - 2;

        // Step 5: Calculate day of the week
        int d0 = (d + x + (31 * m0) / 12) % 7;

        // Step 6: Display result
        System.out.println("Day number: " + d0);

        switch(d0) {
            case 0:
                System.out.println("Sunday");
                break;

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;
        }
    }
}