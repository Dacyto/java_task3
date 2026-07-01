package patterns.strategy;

public class PayPalPayment implements  PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Оплата через Paypal: " + amount + "руб.");
    }
}
