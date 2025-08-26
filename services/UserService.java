package services;

import models.User;

//register user, login user, update profile
public class UserService {

    //String username, String password, String email, String phoneNumber, String address, List<Order> pastOrders add all
    public User registerUser(String username, String password, String email, String phoneNumber, String address){
        User user = new User(username, password, email, phoneNumber, address, null);
        System.out.println("User Registered: " + user.toString());
        return user;
    }

    public boolean loginUser(User user, String password) {
        if(user.getPassword().equals(password)){
            System.out.println("Login Successful");
            return true;
        } else {
            System.out.println("Login Failed");
            return false;
        }
    }

    public void deleteprofile(User user){
        //delete user profile
        user = null;
        System.out.println("Profile Deleted");
    }

    public void updateProfile(User user, String username, String password, String email, String phoneNumber, String address){
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setAddress(address);
        System.out.println("Profile Updated: " + user.toString());
    }

}
