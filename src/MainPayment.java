public class MainPayment {
    public static void main(String[] args) {
        IPaymentProcessor p1 = new PayPalPaymentProcessor();
        IPaymentProcessor p2 = new StripePaymentAdapter(new StripePaymentService());
        IPaymentProcessor p3 = new KaspiPaymentAdapter(new KaspiPaymentService());

        p1.processPayment(1000.0);
        p2.processPayment(2000.0);
        p3.processPayment(3000.0);
    }
}