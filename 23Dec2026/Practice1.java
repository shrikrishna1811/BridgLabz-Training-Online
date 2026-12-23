
public class Practice1 {
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);

        double D = (b*b) - 4 * a * c;
        
        if(D > 0){
            double first_root = (-b + Math.sqrt(D)) / (2 * a);
            double second_root = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("Discriminant : " +D);
            System.out.println("Nature : Two real roots");
            System.out.println("Roots : "+first_root+" , "+second_root);
        }

        else if(D == 0){
            double root = (-b + Math.sqrt(D)) / (2 * a);
            System.out.println("Discriminant : " +D);
            System.out.println("Nature : Two same roots");
            System.out.println("Roots : "+root);
        }

        else{
            System.out.println("Discriminant : " +D);
            System.out.println("Nature : Complex roots");
        }
    }    
}
