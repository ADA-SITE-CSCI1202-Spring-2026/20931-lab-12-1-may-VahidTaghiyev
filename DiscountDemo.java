@FunctionalInterface
interface DiscountCalculator {

    // ===== TODO 1 =====
    double calculate(double price);
}

public class DiscountDemo {
    public static void main(String[] args) {

        // ===== TODO 2 =====
        
        DiscountCalculator firstDiscount = price -> price*0.9;
        
        // ===== TODO 3 =====
        
        DiscountCalculator secondDiscount = price -> price*0.75;
        
        double price = 100;


        // ===== TODO 4 =====

        System.out.println("Price after 10% discount: " + firstDiscount.calculate(price));

        // ===== TODO 5 =====

        System.out.println("Price after 10% discount: " + secondDiscount.calculate(price));

    }
}
