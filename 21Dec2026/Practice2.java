public class Practice2 {
    public static void main(String[] args) {
        double weight = 60;
        boolean priority = true;
        boolean hazardous = true;
        char zone = 'E';
        double heavy_fee = 0.0;
        double price = 0.0;
        double hazard_fee = 0.0;
        double total = 0.0;

        if (zone == 'N'){
            price = 12 * weight;
        }
        else if (zone == 'S'){
            price = 15 * weight;
        }
        else if (zone == 'E'){
            price = 18 * weight;
        }
        else{
            price = 14 * weight;
        }
        
        if (weight > 50){
            heavy_fee = (0.1 * price);
        }

        if(hazardous){
            hazard_fee = 500;
        }

        total = price + heavy_fee + hazard_fee;

        if(priority){
            total = 1.25 * total;
        }

        System.out.println("Zone Base Charge : "+price);
        System.out.println("Heavy fee : "+heavy_fee);
        System.out.println("Hazard fee : "+hazard_fee);
        System.out.println("Total : "+total);
    }
}
