package models;

import java.util.Objects;
import java.util.UUID;

public class Payment {
    private UUID id;
    private Order order;
    private boolean status;
    private String paymentMethod;
    private double amount;
    //,boolean refunded
    private boolean refunded;

    public Payment(String paymentMethod, double amount, Order order, boolean status) {
        this.id = UUID.randomUUID();
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.order = order;
        this.status = status;
        this.refunded = false;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    //,setRefunded
    public void setRefunded(boolean refunded) {
        this.refunded = refunded;
    }

    public boolean isRefunded() {
        return refunded;
    }
    
    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", order=" + (order != null ? order.getId() : "null") +
                ", status=" + status +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", amount=" + amount +
                ", refunded=" + refunded +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Payment payment = (Payment) o;
        return Objects.equals(id, payment.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
