package service;

import model.User;
import util.EmailValidator;
import util.PasswordValidator;

public class UserRegistrationService {
    private EmailValidator emailValidator;
    private PasswordValidator passwordValidator;
    private EmailService emailService;

    public UserRegistrationService(EmailValidator emailValidator, PasswordValidator passwordValidator, EmailService emailService) {
        this.emailValidator = emailValidator;
        this.passwordValidator = passwordValidator;
        this.emailService = emailService;
    }

    public void register(User user){
        emailValidator.validateEmail(user.getEmail());
        passwordValidator.validatePassword(user.getPassword());
        emailService.sendEmail(user.getEmail());
        System.out.println("✅ model.User " + user.getName() + " registered successfully.");
    }



}
