package services;

import java.util.List;

import models.MenuItem;
import models.Restaurant;

//create,get menu,update menu, check availability
public class RestaurantService {
    public Restaurant createRestaurant(String name, String address, String phoneNumber, List<MenuItem> menuItems) {
        Restaurant restaurant = new Restaurant(name, address, phoneNumber, menuItems, true);
        System.out.println("Restaurant Created: " + restaurant.toString());
        return restaurant;
    }

    public void getMenu(Restaurant restaurant) {
        List<MenuItem> menuItems = restaurant.getMenuItems();
        System.out.println("Menu for " + restaurant.getName() + ":");
        for (MenuItem item : menuItems) {
            System.out.println("  - " + item.toString());
        }
    }

    public void updateMenu(Restaurant restaurant, List<MenuItem> menuItems) {
        restaurant.getMenuItems().clear();
        restaurant.getMenuItems().addAll(menuItems);
        System.out.println("Menu Updated: " + restaurant.getMenuItems().toString());
    }

    public void checkAvailability(Restaurant restaurant) {
        if (restaurant.isActive()) {
            System.out.println("Restaurant is Available");
        } else {
            System.out.println("Restaurant is Not Available");
        }
    }

    public void updateRestaurant(Restaurant restaurant, String name, String address, String phoneNumber, boolean isActive, List<MenuItem> menuItems) {
        restaurant.setName(name);
        restaurant.setAddress(address);
        restaurant.setPhoneNumber(phoneNumber);
        restaurant.setActive(isActive);
        restaurant.getMenuItems().clear();
        restaurant.getMenuItems().addAll(menuItems);
        System.out.println("Restaurant Updated: " + restaurant.toString());
    }

}

