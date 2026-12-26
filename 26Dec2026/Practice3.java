
public class Practice3{
    public static void main(String[] args) {
        int[][] arr = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };
        int magicSum = 0;
        boolean magic = true;
        for(int i = 0; i < 3; i++){
            magicSum += arr[0][i];
        }

        for(int i = 0; i < 3; i++){
            int rowSum = 0;
            for(int j = 0; j < 3; j++){
                rowSum += arr[i][j];
            }
            if(rowSum != magicSum){
                System.out.println("Not magic square");
                magic = false;
                break;
            }
        }

        for(int i = 0; i < 3; i++){
            int colSum = 0;
            for(int j = 0; j < 3; j++){
                colSum += arr[j][i];
            }
            if(colSum != magicSum){
                System.out.println("Not magic square");
                magic = false;
                break;
            }
        }

        int firstDiagonalSum = 0;
        for(int i = 0; i < 3; i++){
            firstDiagonalSum += arr[i][i];
        }
        if(firstDiagonalSum != magicSum){
            System.out.println("Not magic square");
            magic = false;
        }

        int secondDiagonalSum = 0;
        for(int i = 0; i < 3; i++){
            secondDiagonalSum += arr[i][3-i-1];
        }
        if(secondDiagonalSum != magicSum){
            System.out.println("Not magic square");
            magic = false;
        }

        if(magic){
            System.out.println("Magic Square");
        }
    }
}
