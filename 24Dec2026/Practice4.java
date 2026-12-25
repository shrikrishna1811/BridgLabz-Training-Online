
public class Practice4 {
    public static void main(String[] args) {
        int rows = Integer.parseInt(args[0]);
        int[][] arr = new int[rows][rows];
        
        for(int i = 0; i < rows; i++){
            arr[i][0] = 1;
            arr[i][i] = 1;
            for(int j = 1; j <= i; j++){
                arr[i][j] = arr[i-1][j-1] + arr[i-1][j];
            }
        }

        for(int i = 0; i < rows; i++){
            for(int j = 0; j <= i; j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }
}
