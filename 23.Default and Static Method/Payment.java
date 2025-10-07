public interface Payment {
    void makePayment(double amount); // Abstract method

    // (Defender Method)
    default void printReceipt(String mode, double amount) {
        System.out.println("Payment of ₹" + amount + " done via " + mode);
    }

    // Static method
    static void paymentGatewayStatus() {
        System.out.println("Payment gateway is UP");
    }
}
