
public class Practice3 {
    public static void main(String[] args) {
        int start_hour = 22;
        int start_min = 45;
        int duration = 195;

        int total_min = (start_hour * 60 + start_min) + duration;
        int total_days = total_min/1440;
        int remaining_min = total_min % 1440;
        int arrival_hour = remaining_min / 60;
        int arrival_min = remaining_min % 60;
        
        System.out.println("Arrival Time: " + arrival_hour + ":" + arrival_min + " (+" + total_days + " day)");
    }    
}
