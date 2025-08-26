package services;

//hashing the password 2nd verify password
public class AuthService {
    public String hashPassword(String password) {
        return String.valueOf(password.hashCode());
    }

    public boolean verifyPassword(String password, String hashedPassword) {
        return hashPassword(password).equals(hashedPassword);
    }

}
