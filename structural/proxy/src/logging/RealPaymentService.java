package logging;

// Real Subject
public class RealPaymentService implements PaymentService {
    @Override
    public void pay(String account, int amount) {
        System.out.println("Paid " + amount + " to " + account);
    }
}
