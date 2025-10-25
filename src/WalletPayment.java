import java.util.HashMap;
import java.util.Scanner;

public class WalletPayment implements ProcessPayment {
    private int walletBalance;
    public static HashMap<String,WalletPayment> WalletIDs=new HashMap<>();

    public WalletPayment(int walletBalance) {
        this.walletBalance=walletBalance;
    }

    @Override
    public PaymentStatus processPayment(PaymentType paymentType, String ID) throws PaymentException {
        boolean validWalletId = ID.matches("^\\d{16}$");


        if(!validWalletId)
        {
            throw new PaymentException("Invalid wallet id. Wallet ID must contain 16 digits");
        }
        else
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("\nEnter amount to be paid: ");
            int amount=sc.nextInt();
            if(WalletIDs.containsKey(ID))
            {
                if(WalletIDs.get(ID).walletBalance<amount)
                {
                    System.out.println("\nInsufficient balance in the wallet");
                    return PaymentStatus.FAILURE;
                }
                WalletIDs.get(ID).walletBalance-=amount;
                System.out.println("\nPayment Successful. Total balance remaining: "+WalletIDs.get(ID).walletBalance);
            }
            else
            {
                WalletIDs.put(ID, new WalletPayment(1000));
                if(WalletIDs.get(ID).walletBalance<amount)
                {
                    System.out.println("Insufficient balance in the wallet");
                    return PaymentStatus.FAILURE;
                }
                WalletIDs.get(ID).walletBalance-=amount;
                System.out.println("\nPayment Successful. Total balance remaining: "+WalletIDs.get(ID).walletBalance);
            }
            return PaymentStatus.SUCCESS;
        }
    }
}
