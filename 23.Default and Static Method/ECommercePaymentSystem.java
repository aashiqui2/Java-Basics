public class ECommercePaymentSystem {
    public static void main(String[] args) {
        // Static method call from interface
        Payment.paymentGatewayStatus();

        // Interface reference (Loose Coupling + Dynamic Binding)
        Payment payment1 = new CreditCardPayment(); 
        Payment payment2 = new UPIPayment();

        payment1.makePayment(1500.0);  
        payment2.makePayment(700.0);   
    }
}
