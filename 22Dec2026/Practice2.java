
public class Practice2 {
    public static void main(String[] args) {
        int st = Integer.parseInt(args[0]);
        int e = Integer.parseInt(args[1]);
        int count = 0;
        System.out.println("Prime numbers in range "+ st +" to "+e);

        for (int num = st; num <= e; num++) {
            boolean prime = true;
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.println(num);
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}
