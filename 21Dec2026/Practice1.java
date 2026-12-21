public class Practice1 {
    public static void main(String[] args) {

        double income = 1400000;
        double base_tax = 0;
        double cess = 0;
        double in_hand = 0;

        if (income > 300000) {
            base_tax += 0.05 * Math.min(income - 300000, 400000);
        }

        if (income > 700000) {
            base_tax += 0.10 * Math.min(income - 700000, 500000);
        }

        if (income > 1200000) {
            base_tax += 0.15 * (income - 1200000);
        }

        cess = 0.04 * base_tax;

        in_hand = income - (base_tax + cess);

        System.out.println("Base tax : " + base_tax);
        System.out.println("Cess : " + cess);
        System.out.println("Total tax : " + (base_tax + cess));
        System.out.println("Net to take home : " + in_hand);
    }
}