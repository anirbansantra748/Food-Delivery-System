package models;
import java.util.Objects;
import java.util.UUID;

public class Order {
    private String id;
    private User user;
    //rseturtne id
    private Restaurant restaurant;
    private MenuItem[] items;
    private double totalPrice;
    private String status; // e.g., "Pending", "In Progress", "Delivered"
    private String deliveryPersonId;
    private String paymentId;

    public Order(User user, Restaurant restaurant, MenuItem[] items, String deliveryPersonId, String paymentId) {
        this.id = UUID.randomUUID().toString();
        this.deliveryPersonId = deliveryPersonId;
        this.paymentId = paymentId;
        this.user = user;
        this.restaurant = restaurant;
        this.items = items;
        this.totalPrice = calculateTotalPrice();
        this.status = "Pending";
    }

    private double calculateTotalPrice() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public MenuItem[] getItems() {
        return items;
    }

    public void setItems(MenuItem[] items) {
        this.items = items;
        this.totalPrice = calculateTotalPrice();
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        // Optionally validate UUID format
        this.id = id;
    }

    public String getDeliveryPersonId() {
        return deliveryPersonId;
    }

    public void setDeliveryPersonId(String deliveryPersonId) {
        this.deliveryPersonId = deliveryPersonId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public MenuItem addItem(MenuItem item) {
        MenuItem[] newItems = new MenuItem[items.length + 1];
        System.arraycopy(items, 0, newItems, 0, items.length);
        newItems[items.length] = item;
        this.items = newItems;
        this.totalPrice = calculateTotalPrice();
        return item;
    }

    public MenuItem removeItem(MenuItem item) {
        int index = -1;
        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(item)) {
                index = i;
                break;
            }
        }
        if (index == -1) return null; // Item not found

        MenuItem[] newItems = new MenuItem[items.length - 1];
        System.arraycopy(items, 0, newItems, 0, index);
        System.arraycopy(items, index + 1, newItems, index, items.length - index - 1);
        this.items = newItems;
        this.totalPrice = calculateTotalPrice();
        return item;
    }

    public boolean finalizepayment(){
        return true;
    }

    public boolean assignDeliveryPerson(String deliveryPersonId){
        this.deliveryPersonId = deliveryPersonId;
        return true;
    }

    //cancel order
    public boolean cancelOrder(){
        this.status = "Cancelled";
        return true;
    }

    public boolean deliverOrder(String reason){
        this.deliveryPersonId = null;
        this.paymentId = null;
        this.status = "Delivered";
        System.out.println("Order delivered successfully. Reason: " + reason);
        return true;
    }
    
    @Override
    public String toString() {
        return "Order{" +
                "id='" + id + '\'' +
                ", user=" + (user != null ? user.getUsername() : "null") +
                ", restaurant=" + (restaurant != null ? restaurant.getName() : "null") +
                ", items=" + (items != null ? items.length : 0) + " items" +
                ", totalPrice=" + totalPrice +
                ", status='" + status + '\'' +
                ", deliveryPersonId='" + deliveryPersonId + '\'' +
                ", paymentId='" + paymentId + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
