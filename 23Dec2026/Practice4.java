
public class Practice4 {
    public static void main(String[] args) {
        char season = args[0].charAt(0);
        int temp = Integer.parseInt(args[1]);

        System.out.println("Season : "+season);
        System.out.println("Temp : "+temp);

        if(season == 'S'){
            if(temp > 28){
                System.out.println("Mode : High Cool");
            }
            else if(temp >= 23 && temp <= 28){
                System.out.println("Mode : Eco Cool");
            }
            else{
                System.out.println("Mode : Fan Only");
            }
        }
        else{
            if(temp < 16){
                System.out.println("Mode : High heat");
            }
            else if(temp >= 16 && temp <= 22){
                System.out.println("Mode : Eco heat");
            }
            else{
                System.out.println("Mode : Fan Only");
            }
        }
    }    
}
