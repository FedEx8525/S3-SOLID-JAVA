package main;

import model.User;
import service.EmailService;
import service.UserRegistrationService;
import util.EmailValidator;
import util.PasswordValidator;

public class Main {
    public static void main(String[] args) {

        User user;
        UserRegistrationService registrationService;
        EmailValidator emailValidator = new EmailValidator();
        PasswordValidator passwordValidator = new PasswordValidator();
        EmailService emailService = new EmailService();

        registrationService = new UserRegistrationService(emailValidator, passwordValidator, emailService);

        try {
            user = new User("Carlos", "carlosaguilar@gamil.com", "1234R");
            registrationService.register(user);
        } catch (IllegalArgumentException e) {
            System.err.println("❌ Registration failed: " + e.getMessage());
        }
    }
}
