import java.util.List;

public class DiscountCalculator {

    public double calculate(double amount, List<DiscountRule> discounts) {
        double result = amount;
        for (DiscountRule discount : discounts) {
            result = discount.applyDiscount(result);
        }
        return result;
    }
}
