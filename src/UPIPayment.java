import java.util.HashMap;

public class UPIPayment implements ProcessPayment{
    private int count=1;
    public static HashMap<String,UPIPayment> UPI_IDs=new HashMap<>();

    @Override
        public PaymentStatus processPayment(PaymentType paymentType,String ID) throws PaymentException {
        boolean validUPI = ID.matches("^[\\w.-]+@[\\w]+$");

        if(!validUPI)
        {
            throw new PaymentException("Invalid UPI ID. UPI ID must be in the format username@bank");
        }
        else
        {
            if(UPI_IDs.containsKey(ID))
            {
                UPI_IDs.get(ID).count++;
                System.out.println("\nPayment Successful. Total transactions: "+UPI_IDs.get(ID).count);
            }
            else
            {
                UPI_IDs.put(ID, new UPIPayment());
                System.out.println("\nPayment Successful. Total transactions: "+UPI_IDs.get(ID).count);
            }
            return PaymentStatus.SUCCESS;
        }
    }
}
