package services;
import models.*;
import java.util.List;


//create order, update order and status,add item, remove item, finalize order, place order,paymnt, handle payment status, handle delivery status, accept order, reject order, dispatchOrder getOrder
//public Order(User user, Restaurant restaurant, MenuItem[] items, String deliveryPersonId, String paymentId)
public class OrderService {

    public Order createOrder(User user, Restaurant restaurant, MenuItem[] items, String deliveryPersonId, String paymentId) {
        Order order = new Order(user, restaurant, items, deliveryPersonId, paymentId);
        System.out.println("Order Created: " + order.toString());
        return order;
    }

    public void updateOrder(Order order, MenuItem[] items) {
        order.setItems(items);
        System.out.println("Order Updated: " + order.toString());
    }

    public void updateOrderStatus(Order order, String status) {
        order.setStatus(status);
        System.out.println("Order Status Updated: " + order.toString());
    }

    public void addItem(Order order, MenuItem item) {
        order.addItem(item);
        System.out.println("Item Added: " + item.toString());
    }

    public void removeItem(Order order, MenuItem item) {
        order.removeItem(item);
        System.out.println("Item Removed: " + item.toString());
    }

    public void finalizeOrder(Order order) {
        order.setStatus("Finalized");
        System.out.println("Order Finalized: " + order.toString());
    }

    public void placeOrder(Order order) {
        order.setStatus("Placed");
        System.out.println("Order Placed: " + order.toString());
    }

    public Payment processPayment(String paymentMethod, double amount, Order order, boolean status) {
        Payment payment = new Payment(paymentMethod, amount, order, status);
        System.out.println("Payment Processed: " + payment.toString());
        return payment;
    }

    public void handlePaymentStatus(Payment payment, boolean status) {
        payment.setStatus(status);
        System.out.println("Payment Status Updated: " + payment.toString());
    }

    public void handleDeliveryStatus(Delivery delivery, boolean status) {
        delivery.setStatus(status);
        System.out.println("Delivery Status Updated: " + delivery.toString());
    }

    public void acceptOrder(Order order) {
        order.setStatus("Accepted");
        System.out.println("Order Accepted: " + order.toString());
    }

    public void rejectOrder(Order order) {
        order.setStatus("Rejected");
        System.out.println("Order Rejected: " + order.toString());
    }

}
