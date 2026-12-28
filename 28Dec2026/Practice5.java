import java.util.ArrayList;

public class Practice5 {
    public static void main(String[] args) {
        ArrayList<Integer> result = new ArrayList<>();
        int[] arr1 = {10,20,20,30,50};
        int[] arr2 = {20,30,30,40,50};
        int i = 0;
        int j = 0;
        while(i < arr1.length && j < arr2.length){
            if(arr1[i] == arr2[j]){
                if(!result.contains(arr1[i])){
                    result.add(arr1[i]);
                    i++;
                    j++;
                }
            }
            else if(arr1[i] < arr2[j]){
                i++;
            }
            else{
                j++;
            }
        }

        for(int k = 0; k < result.size(); k++){
            System.out.print(" "+result.get(k));
        }
    }    
}
