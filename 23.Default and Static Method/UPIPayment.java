public class UPIPayment implements Payment {
    @Override
    public void makePayment(double amount) {
        System.out.println("Processing UPI payment...");
        printReceipt("UPI", amount);
    }
}
