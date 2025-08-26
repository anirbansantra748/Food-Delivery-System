package models;
import java.util.Objects;
import java.util.UUID;

public class Delivery {
    private UUID id;
    private Order order;
    private DeliveryPartner deliveryPerson;
    private boolean status;
    private String deliveryAddress;
    private String deliveryTime;
    private String sourceAddress;

    public Delivery(String deliveryAddress, String deliveryTime, Order order, DeliveryPartner deliveryPerson, boolean status) {
        this.deliveryAddress = deliveryAddress;
        this.sourceAddress = order.getRestaurant().getAddress();
        this.deliveryTime = deliveryTime;
        this.id = UUID.randomUUID();
        this.order = order;
        this.deliveryPerson = deliveryPerson;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(String deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public DeliveryPartner getDeliveryPerson() {
        return deliveryPerson;
    }

    public void setDeliveryPerson(DeliveryPartner deliveryPerson) {
        this.deliveryPerson = deliveryPerson;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getSourceAddress() {
        return sourceAddress;
    }

    public void setSourceAddress(String sourceAddress) {
        this.sourceAddress = sourceAddress;
    }

    public boolean assign(DeliveryPartner dp){
        this.deliveryPerson = dp;
        dp.setAvailable(false);
         return true;
    }

    public boolean pickup(){
        this.status = false;
        return true;
    }

    public boolean outForDelivery(){
        this.status = false;
        return true;
    }

    public boolean deliver(){
        this.status = true;
        return true;
    }

    public boolean cancel(){
        this.status = false;
        this.deliveryPerson.setAvailable(true);
        return true;
    }
    
    @Override
    public String toString() {
        return "Delivery{" +
                "id=" + id +
                ", order=" + (order != null ? order.getId() : "null") +
                ", deliveryPerson=" + (deliveryPerson != null ? deliveryPerson.getName() : "null") +
                ", status=" + status +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", deliveryTime='" + deliveryTime + '\'' +
                ", sourceAddress='" + sourceAddress + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Delivery delivery = (Delivery) o;
        return Objects.equals(id, delivery.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
