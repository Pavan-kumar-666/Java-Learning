package Revision;

public class TR6Methods {
    static double calculateTotal(double basePrice, double taxRate){
        return basePrice+(basePrice*taxRate);
    }
    static double calculateTotal(double basePrice,double...discounts){
        for(double discount:discounts){
            basePrice = basePrice - discount;
        }
        return basePrice;
    }
    public static void main(String[] args) {
        System.out.println(calculateTotal(100.0,0.05));
        System.out.println(calculateTotal(100.0,10.0,5.0,2.5));
    }
}
