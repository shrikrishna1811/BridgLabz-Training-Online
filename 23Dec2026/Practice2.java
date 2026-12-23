
public class Practice2 {
    public static void main(String[] args) {

        char room = args[0].charAt(0);
        int nights = Integer.parseInt(args[1]);
        boolean peakSeason = Boolean.parseBoolean(args[2]);
        boolean weekend = Boolean.parseBoolean(args[3]);
        boolean breakfast = Boolean.parseBoolean(args[4]);

        double price = 0.0;

        switch(room) {
            case 'S':
                price = 2500;
                break;

            case 'D':
                price = 4000;
                break;

            case 'U':
                price = 7000;
                break;

            default:
                System.out.println("Invalid room type");
                return;
        }

        if(peakSeason) {
            price = price + (0.25 * price);
        }

        if(weekend) {
            price += 500;
        }

        if(breakfast) {
            price += 350;
        }

        System.out.println("Nightly rate: " + price);
        price = price * nights;
        System.out.println("Total charges: " + price);
    }
}
