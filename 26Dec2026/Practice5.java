
import java.util.HashMap;
public class Practice5 {
    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 7, 9, 2, 5};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            if(map.containsKey(arr[i])){
                System.out.println("First Repeat Found: " + arr[i] + " (at Position " + (i + 1) + ")");
                return;
            }
            map.put(arr[i], 1);
        }
        System.out.println("No repeating element found");
    }
}
