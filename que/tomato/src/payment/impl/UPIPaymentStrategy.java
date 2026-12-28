package payment.impl;

import payment.PaymentStrategy;

public class UPIPaymentStrategy implements PaymentStrategy{
    private final String upiId;

    public UPIPaymentStrategy(String upiId){
        this.upiId=upiId;
    }

    @Override
    public boolean pay(double amount){
        System.out.println("Paid " + amount + " using UPI: " + upiId);
        return true;
    }
}
