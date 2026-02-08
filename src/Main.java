import java.util.List;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem(new OrderItem("Телефон", 1, 600999));
        order.addItem(new OrderItem("Наушники", 2, 20000));

        order.setPayment(new CreditCardPayment());
        order.setDelivery(new CourierDelivery());

        DiscountCalculator calculator = new DiscountCalculator();
        double total = order.getTotalPrice();

        double finalPrice = calculator.calculate(
                total,
                List.of(
                        new DiscountPercentage(15),
                        new DiscountStable(7500)
                )
        );

        order.pay(finalPrice);
        order.deliver();

        INotification notification = new EmailNotification();
        notification.sendNotification("Заказ оформлен!");
    }
}
