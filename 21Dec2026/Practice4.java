
public class Practice4 {
    public static void main(String[] args) {
        int hour = Integer.parseInt(args[0]);
        int minute = Integer.parseInt(args[1]);
        double hour_angle = (hour % 12) * 30 + minute * 0.5;
        double minute_angle = minute * 6;
        double angle = Math.abs(hour_angle - minute_angle);
        
        if (angle > 180){
            angle = 360 - angle;
        }

        System.out.println("Angle : "+angle);
    }
}
