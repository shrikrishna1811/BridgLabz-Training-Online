
public class Practice2 {
    public static void main(String[] args) {
        int[][] arr = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        for(int i = 0; i <= 2; i++){
            for(int j = i; j <= 2; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for(int i = 0; i <= 2; i++){
            int left = 0;
            int right = 2;
            int temp = arr[i][left];
            arr[i][left] = arr[i][right];
            arr[i][right] = temp;
        }

        for(int i = 0; i <= 2; i++){
            for(int j = 0; j <= 2; j++){
                System.out.print(" "+arr[i][j]);
            }
            System.out.println();
        }
    }
}
