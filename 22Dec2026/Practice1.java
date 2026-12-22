
public class Practice1 {
    public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);
        int i = num;
        int ans = 0;
        while(i > 0){
            int dig = i%10;
            ans += dig*dig*dig;
            i = i/10;
        }
        if(ans == num){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not armstrong number");
        }
    }
}
