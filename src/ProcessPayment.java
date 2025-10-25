public interface ProcessPayment {
    public  PaymentStatus processPayment(PaymentType paymentType,String ID) throws PaymentException;

}
