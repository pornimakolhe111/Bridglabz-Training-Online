package Dec28;

public class ParcelTierType {
    public static void main(String[] args) {
        boolean fragile = true;
        boolean perishable = false;
        boolean express = true;
        int distance = 250;

        int rate = 0;
        if(fragile){
            rate = rate + 40;
        }
        if(perishable){
            rate = rate +50;
        }
        if(express){
            rate = rate + 30;
        }
        if(distance > 200){
            rate = rate + 20;
        }
        System.out.println(rate);
        if(rate >= 80){
            System.out.println("Tier-1 Urgent");
        }else if(rate >+ 40){
            System.out.println("Tier-2 Fast");
        }else {
            System.out.println("Tier -3 Standard");
        }
    }
}
