public class PaymentException extends Exception {

    public PaymentException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return ("\nPaymentException: "+super.getMessage());
    }
}
