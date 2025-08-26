import models.*;
import services.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static UserService userService = new UserService();
    private static OrderService orderService = new OrderService();
    private static RestaurantService restaurantService = new RestaurantService();
    private static PaymentService paymentService = new PaymentService();
    private static AuthService authService = new AuthService();

    // Global data storage
    private static List<User> users = new ArrayList<>();
    private static List<Restaurant> restaurants = new ArrayList<>();
    private static List<Order> orders = new ArrayList<>();
    private static List<DeliveryPartner> deliveryPartners = new ArrayList<>();
    private static User currentUser = null;

    public static void main(String[] args) {
        System.out.println("*** Welcome to Food Delivery System ***");
        System.out.println("=====================================");

        // Initialize dummy data
        initializeDummyData();

        // Main menu loop
        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    userRegistration();
                    break;
                case 2:
                    userLogin();
                    break;
                case 3:
                    if (currentUser != null) {
                        userDashboard();
                    } else {
                        System.out.println("Please login first!");
                    }
                    break;
                case 4:
                    viewAllRestaurants();
                    break;
                case 5:
                    searchRestaurants();
                    break;
                case 6:
                    viewAllUsers();
                    break;
                case 7:
                    viewAllOrders();
                    break;
                case 8:
                    System.out.println("Thank you for using Food Delivery System!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            System.out.println("\n" + "=".repeat(50) + "\n");
        }
    }

    private static void initializeDummyData() {
        System.out.println("Initializing system with dummy data...\n");

        // Create dummy users
        users.add(userService.registerUser("john_doe", "password123", "john@example.com", "1234567890", "123 Main St"));
        users.add(
                userService.registerUser("jane_smith", "password456", "jane@example.com", "9876543210", "456 Oak Ave"));
        users.add(
                userService.registerUser("bob_wilson", "password789", "bob@example.com", "5551234567", "789 Pine St"));

        // Create dummy restaurants with menu items
        List<MenuItem> pizzaMenu = new ArrayList<>();
        pizzaMenu.add(new MenuItem("Margherita Pizza", "Classic tomato and mozzarella", 12.99, "pizza_palace", true));
        pizzaMenu.add(new MenuItem("Pepperoni Pizza", "Spicy pepperoni with cheese", 14.99, "pizza_palace", true));
        pizzaMenu.add(new MenuItem("BBQ Chicken Pizza", "BBQ sauce with grilled chicken", 16.99, "pizza_palace", true));
        pizzaMenu.add(new MenuItem("Veggie Supreme", "Fresh vegetables with cheese", 13.99, "pizza_palace", true));

        List<MenuItem> burgerMenu = new ArrayList<>();
        burgerMenu
                .add(new MenuItem("Classic Burger", "Beef patty with lettuce and tomato", 8.99, "burger_house", true));
        burgerMenu
                .add(new MenuItem("Chicken Burger", "Grilled chicken with special sauce", 9.99, "burger_house", true));
        burgerMenu.add(new MenuItem("Veggie Burger", "Plant-based patty with avocado", 10.99, "burger_house", true));
        burgerMenu.add(new MenuItem("Cheese Fries", "Crispy fries with melted cheese", 4.99, "burger_house", true));

        List<MenuItem> sushiMenu = new ArrayList<>();
        sushiMenu.add(new MenuItem("California Roll", "Crab, avocado, and cucumber", 11.99, "sushi_master", true));
        sushiMenu.add(new MenuItem("Salmon Nigiri", "Fresh salmon over rice", 8.99, "sushi_master", true));
        sushiMenu.add(new MenuItem("Dragon Roll", "Eel and avocado roll", 15.99, "sushi_master", true));
        sushiMenu.add(new MenuItem("Miso Soup", "Traditional Japanese soup", 3.99, "sushi_master", true));

        restaurants.add(new Restaurant("Pizza Palace", "123 Pizza St", "555-0101", pizzaMenu, true));
        restaurants.add(new Restaurant("Burger House", "456 Burger Ave", "555-0102", burgerMenu, true));
        restaurants.add(new Restaurant("Sushi Master", "789 Sushi Rd", "555-0103", sushiMenu, true));

        // Create dummy delivery partners
        deliveryPartners.add(new DeliveryPartner("Mike Johnson", "555-1001", "ABC123", "Motorcycle"));
        deliveryPartners.add(new DeliveryPartner("Sarah Davis", "555-1002", "XYZ789", "Bicycle"));
        deliveryPartners.add(new DeliveryPartner("Tom Wilson", "555-1003", "DEF456", "Car"));

        System.out.println("Dummy data initialized successfully!");
        System.out.println("   - " + users.size() + " users");
        System.out.println("   - " + restaurants.size() + " restaurants");
        System.out.println("   - " + deliveryPartners.size() + " delivery partners\n");
    }

    private static void displayMainMenu() {
        System.out.println("MAIN MENU");
        System.out.println("1. User Registration");
        System.out.println("2. User Login");
        System.out.println("3. User Dashboard " + (currentUser != null ? "(" + currentUser.getUsername() + ")" : ""));
        System.out.println("4. View All Restaurants");
        System.out.println("5. Search Restaurants");
        System.out.println("6. View All Users");
        System.out.println("7. View All Orders");
        System.out.println("8. Exit");
    }

    private static void userRegistration() {
        System.out.println("\nUSER REGISTRATION");
        System.out.println("====================");

        String username = getStringInput("Enter username: ");
        String password = getStringInput("Enter password: ");
        String email = getStringInput("Enter email: ");
        String phone = getStringInput("Enter phone number: ");
        String address = getStringInput("Enter address: ");

        User newUser = userService.registerUser(username, password, email, phone, address);
        users.add(newUser);

        System.out.println("Registration successful! You can now login.");
    }

    private static void userLogin() {
        System.out.println("\nUSER LOGIN");
        System.out.println("=============");

        String username = getStringInput("Enter username: ");
        String password = getStringInput("Enter password: ");

        User user = users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);

        if (user != null && userService.loginUser(user, password)) {
            currentUser = user;
            System.out.println("Login successful! Welcome, " + user.getUsername() + "!");
        } else {
            System.out.println("Invalid username or password!");
        }
    }

    private static void userDashboard() {
        while (true) {
            System.out.println("\nUSER DASHBOARD - " + currentUser.getUsername().toUpperCase());
            System.out.println("=================================");
            System.out.println("1. Browse Restaurants");
            System.out.println("2. Place New Order");
            System.out.println("3. View My Orders");
            System.out.println("4. Search Menu Items");
            System.out.println("5. Update Profile");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    browseRestaurants();
                    break;
                case 2:
                    placeNewOrder();
                    break;
                case 3:
                    viewMyOrders();
                    break;
                case 4:
                    searchMenuItems();
                    break;
                case 5:
                    updateProfile();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void browseRestaurants() {
        System.out.println("\nBROWSE RESTAURANTS");
        System.out.println("=====================");

        for (int i = 0; i < restaurants.size(); i++) {
            Restaurant restaurant = restaurants.get(i);
            System.out.println((i + 1) + ". " + restaurant.getName());
            System.out.println("   Address: " + restaurant.getAddress());
            System.out.println("   Phone: " + restaurant.getPhoneNumber());
            System.out.println("   Menu Items: " + restaurant.getMenuItems().size());
            System.out.println("   " + (restaurant.isActive() ? "Open" : "Closed"));
            System.out.println();
        }

        int choice = getIntInput("Enter restaurant number to view menu (0 to go back): ");
        if (choice > 0 && choice <= restaurants.size()) {
            viewRestaurantMenu(restaurants.get(choice - 1));
        }
    }

    private static void viewRestaurantMenu(Restaurant restaurant) {
        System.out.println("\nMENU - " + restaurant.getName().toUpperCase());
        System.out.println("=".repeat(30));

        List<MenuItem> menuItems = restaurant.getMenuItems();
        for (int i = 0; i < menuItems.size(); i++) {
            MenuItem item = menuItems.get(i);
            System.out.println((i + 1) + ". " + item.getName());
            System.out.println("   Price: $" + item.getPrice());
            System.out.println("   Description: " + item.getDescription());
            System.out.println("   " + (item.isAvailable() ? "Available" : "Not Available"));
            System.out.println();
        }
    }

    private static void placeNewOrder() {
        System.out.println("\nPLACE NEW ORDER");
        System.out.println("=================");

        // Select restaurant
        System.out.println("Select a restaurant:");
        for (int i = 0; i < restaurants.size(); i++) {
            System.out.println((i + 1) + ". " + restaurants.get(i).getName());
        }

        int restaurantChoice = getIntInput("Enter restaurant number: ");
        if (restaurantChoice < 1 || restaurantChoice > restaurants.size()) {
            System.out.println("Invalid restaurant choice!");
            return;
        }

        Restaurant selectedRestaurant = restaurants.get(restaurantChoice - 1);
        List<MenuItem> selectedItems = new ArrayList<>();

        // Select menu items
        while (true) {
            System.out.println("\nCurrent order items: " + selectedItems.size());
            if (!selectedItems.isEmpty()) {
                double total = selectedItems.stream().mapToDouble(MenuItem::getPrice).sum();
                System.out.println("Total: $" + String.format("%.2f", total));
            }

            System.out.println("\n1. Add item to order");
            System.out.println("2. Remove item from order");
            System.out.println("3. View current order");
            System.out.println("4. Place order");
            System.out.println("5. Cancel order");

            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1:
                    addItemToOrder(selectedRestaurant, selectedItems);
                    break;
                case 2:
                    removeItemFromOrder(selectedItems);
                    break;
                case 3:
                    viewCurrentOrder(selectedItems);
                    break;
                case 4:
                    if (!selectedItems.isEmpty()) {
                        finalizeOrder(selectedRestaurant, selectedItems);
                        return;
                    } else {
                        System.out.println("Order is empty!");
                    }
                    break;
                case 5:
                    System.out.println("Order cancelled!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addItemToOrder(Restaurant restaurant, List<MenuItem> selectedItems) {
        System.out.println("\nAvailable items:");
        List<MenuItem> availableItems = restaurant.getMenuItems().stream()
                .filter(MenuItem::isAvailable)
                .collect(Collectors.toList());

        for (int i = 0; i < availableItems.size(); i++) {
            MenuItem item = availableItems.get(i);
            System.out.println((i + 1) + ". " + item.getName() + " - $" + item.getPrice());
        }

        int choice = getIntInput("Enter item number to add: ");
        if (choice > 0 && choice <= availableItems.size()) {
            selectedItems.add(availableItems.get(choice - 1));
            System.out.println("Item added to order!");
        } else {
            System.out.println("Invalid item choice!");
        }
    }

    private static void removeItemFromOrder(List<MenuItem> selectedItems) {
        if (selectedItems.isEmpty()) {
            System.out.println("No items in order!");
            return;
        }

        System.out.println("\nCurrent order items:");
        for (int i = 0; i < selectedItems.size(); i++) {
            MenuItem item = selectedItems.get(i);
            System.out.println((i + 1) + ". " + item.getName() + " - $" + item.getPrice());
        }

        int choice = getIntInput("Enter item number to remove: ");
        if (choice > 0 && choice <= selectedItems.size()) {
            selectedItems.remove(choice - 1);
            System.out.println("Item removed from order!");
        } else {
            System.out.println("Invalid item choice!");
        }
    }

    private static void viewCurrentOrder(List<MenuItem> selectedItems) {
        if (selectedItems.isEmpty()) {
            System.out.println("No items in order!");
            return;
        }

        System.out.println("\nCURRENT ORDER");
        System.out.println("================");
        for (int i = 0; i < selectedItems.size(); i++) {
            MenuItem item = selectedItems.get(i);
            System.out.println((i + 1) + ". " + item.getName() + " - $" + item.getPrice());
        }
        double total = selectedItems.stream().mapToDouble(MenuItem::getPrice).sum();
        System.out.println("Total: $" + String.format("%.2f", total));
    }

    private static void finalizeOrder(Restaurant restaurant, List<MenuItem> selectedItems) {
        System.out.println("\nFINALIZING ORDER");
        System.out.println("==================");

        double total = selectedItems.stream().mapToDouble(MenuItem::getPrice).sum();
        System.out.println("Order Summary:");
        System.out.println("Restaurant: " + restaurant.getName());
        System.out.println("Items: " + selectedItems.size());
        System.out.println("Total: $" + String.format("%.2f", total));

        String confirm = getStringInput("Confirm order? (yes/no): ");
        if (confirm.toLowerCase().equals("yes")) {
            // Create order
            MenuItem[] itemsArray = selectedItems.toArray(new MenuItem[0]);
            Order order = orderService.createOrder(currentUser, restaurant, itemsArray, null, null);
            orders.add(order);

            // Process payment
            Payment payment = paymentService.initiatePayment("Credit Card", order, total);

            // Assign delivery partner
            DeliveryPartner deliveryPartner = deliveryPartners.stream()
                    .filter(dp -> dp.isAvailable())
                    .findFirst()
                    .orElse(null);

            if (deliveryPartner != null) {
                Delivery delivery = new Delivery(currentUser.getAddress(), "30 minutes", order, deliveryPartner, false);
                delivery.assign(deliveryPartner);
                delivery.outForDelivery();
                delivery.deliver();
                orderService.updateOrderStatus(order, "Delivered");
            }

            System.out.println("Order placed successfully!");
            System.out.println("Order ID: " + order.getId());
            System.out.println("Estimated delivery time: 30 minutes");
        } else {
            System.out.println("Order cancelled!");
        }
    }

    private static void viewMyOrders() {
        System.out.println("\nMY ORDERS");
        System.out.println("============");

        List<Order> userOrders = orders.stream()
                .filter(order -> order.getUser().getId().equals(currentUser.getId()))
                .collect(Collectors.toList());

        if (userOrders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        for (int i = 0; i < userOrders.size(); i++) {
            Order order = userOrders.get(i);
            System.out.println((i + 1) + ". Order ID: " + order.getId());
            System.out.println("   Restaurant: " + order.getRestaurant().getName());
            System.out.println("   Items: " + order.getItems().length);
            System.out.println("   Total: $" + String.format("%.2f", order.getTotalPrice()));
            System.out.println("   Status: " + order.getStatus());
            System.out.println();
        }
    }

    private static void searchMenuItems() {
        System.out.println("\nSEARCH MENU ITEMS");
        System.out.println("====================");

        String searchTerm = getStringInput("Enter search term: ").toLowerCase();
        List<MenuItem> foundItems = new ArrayList<>();

        for (Restaurant restaurant : restaurants) {
            for (MenuItem item : restaurant.getMenuItems()) {
                if (item.getName().toLowerCase().contains(searchTerm) ||
                        item.getDescription().toLowerCase().contains(searchTerm)) {
                    foundItems.add(item);
                }
            }
        }

        if (foundItems.isEmpty()) {
            System.out.println("No items found matching '" + searchTerm + "'");
        } else {
            System.out.println("Found " + foundItems.size() + " items:");
            for (int i = 0; i < foundItems.size(); i++) {
                MenuItem item = foundItems.get(i);
                System.out.println((i + 1) + ". " + item.getName());
                System.out.println("   Price: $" + item.getPrice());
                System.out.println("   Description: " + item.getDescription());
                System.out.println("   Available at: " + getRestaurantNameByItem(item));
                System.out.println();
            }
        }
    }

    private static String getRestaurantNameByItem(MenuItem item) {
        return restaurants.stream()
                .filter(r -> r.getMenuItems().contains(item))
                .map(Restaurant::getName)
                .findFirst()
                .orElse("Unknown Restaurant");
    }

    private static void updateProfile() {
        System.out.println("\nUPDATE PROFILE");
        System.out.println("=================");

        System.out.println("Current profile:");
        System.out.println("Username: " + currentUser.getUsername());
        System.out.println("Email: " + currentUser.getEmail());
        System.out.println("Phone: " + currentUser.getPhoneNumber());
        System.out.println("Address: " + currentUser.getAddress());

        System.out.println("\nEnter new information (press Enter to keep current value):");

        String username = getStringInput("New username: ");
        String password = getStringInput("New password: ");
        String email = getStringInput("New email: ");
        String phone = getStringInput("New phone: ");
        String address = getStringInput("New address: ");

        userService.updateProfile(currentUser,
                username.isEmpty() ? currentUser.getUsername() : username,
                password.isEmpty() ? currentUser.getPassword() : password,
                email.isEmpty() ? currentUser.getEmail() : email,
                phone.isEmpty() ? currentUser.getPhoneNumber() : phone,
                address.isEmpty() ? currentUser.getAddress() : address);

        System.out.println("Profile updated successfully!");
    }

    private static void viewAllRestaurants() {
        System.out.println("\nALL RESTAURANTS");
        System.out.println("==================");

        for (Restaurant restaurant : restaurants) {
            System.out.println("Restaurant: " + restaurant.getName());
            System.out.println("   Address: " + restaurant.getAddress());
            System.out.println("   Phone: " + restaurant.getPhoneNumber());
            System.out.println("   Menu Items: " + restaurant.getMenuItems().size());
            System.out.println("   " + (restaurant.isActive() ? "Open" : "Closed"));
            System.out.println();
        }
    }

    private static void searchRestaurants() {
        System.out.println("\nSEARCH RESTAURANTS");
        System.out.println("====================");

        String searchTerm = getStringInput("Enter restaurant name or cuisine: ").toLowerCase();
        List<Restaurant> foundRestaurants = restaurants.stream()
                .filter(r -> r.getName().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());

        if (foundRestaurants.isEmpty()) {
            System.out.println("No restaurants found matching '" + searchTerm + "'");
        } else {
            System.out.println("Found " + foundRestaurants.size() + " restaurants:");
            for (Restaurant restaurant : foundRestaurants) {
                System.out.println("Restaurant: " + restaurant.getName());
                System.out.println("   Address: " + restaurant.getAddress());
                System.out.println("   Phone: " + restaurant.getPhoneNumber());
                System.out.println();
            }
        }
    }

    private static void viewAllUsers() {
        System.out.println("\nALL USERS");
        System.out.println("============");

        for (User user : users) {
            System.out.println("User: " + user.getUsername());
            System.out.println("   Email: " + user.getEmail());
            System.out.println("   Phone: " + user.getPhoneNumber());
            System.out.println("   Address: " + user.getAddress());
            System.out.println();
        }
    }

    private static void viewAllOrders() {
        System.out.println("\nALL ORDERS");
        System.out.println("=============");

        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        for (int i = 0; i < orders.size(); i++) {
            Order order = orders.get(i);
            System.out.println((i + 1) + ". Order ID: " + order.getId());
            System.out.println("   Customer: " + order.getUser().getUsername());
            System.out.println("   Restaurant: " + order.getRestaurant().getName());
            System.out.println("   Items: " + order.getItems().length);
            System.out.println("   Total: $" + String.format("%.2f", order.getTotalPrice()));
            System.out.println("   Status: " + order.getStatus());
            System.out.println();
        }
    }

    // Utility methods
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
