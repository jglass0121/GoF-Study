package strategy.ex1;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.setPaymentStrategy(
                new CreditCardPayment("Jhon","12123414")
        );

        cart.check(100);


        cart.setPaymentStrategy(
                new PayPalPayment("jac@na")
        );
        cart.check(1000);


    }
}
