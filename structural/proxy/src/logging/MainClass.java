package logging;

// Client
public class MainClass {
    public static void main(String[] args) {
        PaymentService service = new LoggingPaymentProxy(new RealPaymentService());
        service.pay("Alice", 500);
    }
}
