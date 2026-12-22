
public class Practice4 {
    public static void main(String[] args) {
        int[][] arr = {
            {10,20,30},
            {40,50,60},
            {70,80,90}
        };

        int n = 3;
        
        int primary = 0;
        int secondary = 0;

        for(int i = 0; i < 3; i++){
            primary += arr[i][i];
        }

        System.out.println("Primary sum : "+primary);

        for(int i = 0; i < 3; i++){
            secondary += arr[i][n-i-1];
        }

        System.out.println("Secondary sum : "+secondary);
    }
}
