package logging;

// Proxy
public class LoggingPaymentProxy implements PaymentService {
    private final PaymentService realService;

    LoggingPaymentProxy(PaymentService realService) {
        this.realService = realService;
    }

    @Override
    public void pay(String account, int amount) {
        System.out.println("[LOG] pay started: account=" + account + ", amount=" + amount);
        realService.pay(account, amount);
        System.out.println("[LOG] pay finished");
    }
}
