public class DiscountStable implements DiscountRule {
    private double discount;

    public DiscountStable(double discount) {
        this.discount = discount;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - discount;
    }
}
