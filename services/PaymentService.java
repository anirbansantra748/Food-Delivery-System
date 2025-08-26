package services;

import models.Order;
import models.Payment;

//initiatePayment and handleCallback and refund and getPaymentStatus
public class PaymentService {
    public Payment initiatePayment(String paymentMethod, Order order, double amount){
        Payment payment = new Payment(paymentMethod, amount, order, false);
        System.out.println("Payment initiated: " + payment.toString());
        return payment;
    }



    public void refund(Payment payment,String reason) {
        payment.setRefunded(true);
        System.out.println("Refund processed for payment ID: " + payment.getId() + " Reason: " + reason);
    }

    public boolean getPaymentStatus(Payment payment) {
        return payment.isStatus();
    }
    
}
