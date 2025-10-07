public class CreditCardPayment implements Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Processing credit card payment...");
        printReceipt("Credit Card", amount);
    }
}
