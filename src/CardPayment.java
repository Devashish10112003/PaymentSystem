import java.util.HashMap;

public class CardPayment implements ProcessPayment{

    private int count=1;
    public static HashMap<String,CardPayment> CardNumbers=new HashMap<>();
    @Override
    public PaymentStatus processPayment(PaymentType paymentType,String ID) throws PaymentException {
        boolean validCardNumber = ID.matches("^\\d{16}$");

        if(!validCardNumber)
        {
            throw new PaymentException("Invalid Card Details. Card Number must be 16 numbers long");
        }
        else
        {
            if(CardNumbers.containsKey(ID))
            {
                CardNumbers.get(ID).count++;
                System.out.println("\nPayment Successful. Total transactions: "+CardNumbers.get(ID).count);
            }
            else
            {
                CardNumbers.put(ID, new CardPayment());
                System.out.println("\nPayment Successful."+CardNumbers.get(ID).count);
            }
            return PaymentStatus.SUCCESS;
        }
    }
}
