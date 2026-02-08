public class DiscountPercentage implements DiscountRule {
    private double percent;

    public DiscountPercentage(double percent) {
        this.percent = percent;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * percent / 100);
    }
}
