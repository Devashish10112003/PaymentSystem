import java.util.Scanner;

public class PaymentProcessorApplication {

    public static void main(String[] args) {
        boolean flag = true;
        while (flag) {
            System.out.println("\n\nPlease select a payment method and enter the name");
            System.out.println("\n\n1. UPI 2. CARD 3. WALLET");
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            PaymentType paymentType = PaymentType.valueOf(input.toUpperCase());
            PaymentStatus statusOfPayment = PaymentStatus.FAILURE;


            try{
                switch (paymentType) {
                    case UPI:
                        System.out.println("\nPlease enter your upi ID: ");
                        String UPI_ID = sc.nextLine();
                        ProcessPayment upiPayment = new UPIPayment();
                        statusOfPayment = upiPayment.processPayment(paymentType, UPI_ID);
                        System.out.println("The status of the payment is: "+statusOfPayment);
                        break;
                    case CARD:
                        System.out.println("Please enter your card number: ");
                        String CardNumber = sc.nextLine();
                        ProcessPayment cardPayment = new CardPayment();
                        statusOfPayment = cardPayment.processPayment(paymentType, CardNumber);
                        System.out.println("The status of the payment is: "+statusOfPayment);
                        break;
                    case WALLET:
                        System.out.println("Please enter your wallet ID: ");
                        String WalletID = sc.nextLine();
                        ProcessPayment walletPayment = new WalletPayment(1000);
                        statusOfPayment = walletPayment.processPayment(paymentType, WalletID);
                        System.out.println("The status of the payment is: "+statusOfPayment);
                        break;
                    default:
                        throw new PaymentException("Invalid Payment Type. Please select a valid payment method");
                }
            }
            catch (PaymentException e) {
                System.out.println(e.getMessage());
            }
            System.out.println("Do you want to continue? y/n");
            String continueInput = sc.nextLine();
            flag= continueInput.equalsIgnoreCase("y");

        }
        System.out.println("PaymentProcessorApplication");

    }
}
