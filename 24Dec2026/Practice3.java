public class Practice3 {
    public static void main(String[] args) {
        int[][] arr = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int saddle_row = -1;
        int saddle_col = -1;

        for(int i = 0; i < 3; i++) {
            int row_min = arr[i][0];
            int min_col = 0;
            for(int j = 0; j <= 2; j++) {
                if(arr[i][j] < row_min) {
                    row_min = arr[i][j];
                    min_col = j;
                }
            }

            int col_max = arr[0][min_col];

            for(int k = 0; k <= 2; k++) {
                if(arr[k][min_col] > col_max) {
                    col_max = arr[k][min_col];
                }
            }

            if(row_min == col_max) {
                saddle_row = i+1;
                saddle_col = min_col+1;
                break;
            }
        }

        System.out.println("Row : " + saddle_row);
        System.out.println("Col : " + saddle_col);
    }
}