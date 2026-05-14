package strategy.ex1;

public class CreditCardPayment implements PaymentStrategy{

    private String name;
    private String cardName;

    public CreditCardPayment(String name, String cardName) {
        this.name = name;
        this.cardName = cardName;
    }

    @Override
    public void pay(int amount) {
        System.out.println(amount + " paid with credit card");
    }
}
