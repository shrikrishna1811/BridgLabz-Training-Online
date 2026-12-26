
public class Practice2 {
    public static void main(String[] args) {
        double total = 0.0;
        int[] arr = {500, 0, 1200, 99999, 300};
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == 99999){
                System.out.println("Emergency freeze triggered");
                System.out.println("Audited Valid Total : "+total);
                break;
            }
            else if(arr[i] == 0){
                System.out.println("Skipped cancelled slip");
            }
            else{
                total += arr[i];
            }
        }
    }
}
