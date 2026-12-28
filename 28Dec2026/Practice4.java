import java.util.Scanner;

public class Practice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Is product fragile?(true/false) : ");
        boolean fragile = sc.nextBoolean();
        System.out.println("Is product perishable?(true/false) : ");
        boolean perishable = sc.nextBoolean();
        System.out.println("Is product express?(true/false) : ");
        boolean express = sc.nextBoolean();
        System.out.println("Enter distance : ");
        double distance = sc.nextDouble();
        int points = 0;
        String priority = "";

        if(fragile){
            points += 40;
        }
        if(perishable){
            points += 50;
        }
        if(express){
            points += 30;
        }

        if(distance > 200){
            points += 20;
        }

        if(points >= 80){
            priority = " Tier 1: Urgent";
        }
        else if(points >= 40 && points < 80){
            priority = "Tier 2: Fast";
        }
        else{
            priority = "Tier 3: Standard";
        }

        System.out.println("Priority  score : "+points);
        System.out.println("Tier : "+priority);
        
        sc.close();
    }    
}
