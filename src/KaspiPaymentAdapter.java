public class KaspiPaymentAdapter implements IPaymentProcessor {
    private KaspiPaymentService kaspiService;

    public KaspiPaymentAdapter(KaspiPaymentService kaspiService) {
        this.kaspiService = kaspiService;
    }

    public void processPayment(double amount) {
        kaspiService.payWithQR(amount);
    }
}