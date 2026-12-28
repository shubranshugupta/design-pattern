package payment.impl;

import payment.PaymentStrategy;

public class CardPaymentStrategy implements PaymentStrategy {
    private final String cardNumber;

    public CardPaymentStrategy(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid " + amount + " using Card: ****" + cardNumber.substring(cardNumber.length()-4));
        return true;
    }
    
}
