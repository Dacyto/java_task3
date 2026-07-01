package patterns.demo;

import patterns.builder.*;
import patterns.strategy.*;
import patterns.adapter.*;
import patterns.chain.*;
import patterns.decorator.*;
import patterns.proxy.*;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Builder (Строитель) ===\n");
        User user = new User.Builder("Jack", "Benton")
                .age(28)
                .phone("+123456789")
                .build();
        System.out.println(user);

        System.out.println("\n=== 2. Strategy (Стратегия) ===\n");
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(100);
        cart.setPaymentStrategy(new PayPalPayment());
        cart.checkout(200);

        System.out.println("\n=== 3. Chain of Responsibility (Цепочка обязанностей) ===\n");
        SupportSystem support = new SupportSystem();

        support.handleRequest(SupportLevel.L3);

        System.out.println("\n=== 4. Proxy (Прокси) ===\n");
        Image image = new ProxyImage("photo.jpg");
        image.display(); // Загружает и отображает
        image.display(); // Только отображает (уже загружено)

        System.out.println("\n=== 5. Decorator (Декоратор) ===\n");
        Pizza pizza = new SimplePizza();
        System.out.println(pizza.getDescription() + " = $" + pizza.getCost());

        Pizza cheesePizza = new CheeseDecorator(new SimplePizza());
        System.out.println(cheesePizza.getDescription() + " = $" + cheesePizza.getCost());

        System.out.println("\n=== 6. Adapter (Адаптер) ===\n");
        USBCable usb = new USBCable();
        TypeC typeC = new USBToTypeCAdapter(usb);
        typeC.connectWithTypeC();
    }
}
