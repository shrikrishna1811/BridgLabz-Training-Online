
public class Practice4 {
    public static void main(String[] args) {
        int[] arr = {1, 7, 3, 6, 5, 6};
        int total = 0;
        int left = 0;
        int right = 0;
        int balance = -1;
        for(int i = 0; i < arr.length; i++){
            total += arr[i];
        }
        for(int i = 1; i < arr.length-1; i++){
            left += arr[i-1];
            right = total - left - arr[i];
            if(left == right){
                balance = i+1;
                System.out.println("Balance point : "+balance);
                break;
            }
        }
        if(balance == -1){
            System.out.println("Balance point not found");
        }
    }
}
