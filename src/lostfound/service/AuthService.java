package lostfound.service;

import lostfound.db.DataStore;
import lostfound.model.*;
import lostfound.util.*;
import lostfound.exceptions.*;
import java.util.Optional;

public class AuthService {
    private final DataStore ds;

    public AuthService(DataStore ds) { this.ds = ds; }

    public User login(String email, String password) throws AuthenticationException {
        Optional<User> u = ds.findUserByEmail(email);
        if (u.isEmpty() || !PasswordUtil.verify(password, u.get().getPasswordHash()))
            throw new AuthenticationException("Incorrect e-mail or password.");
        return u.get();
    }

    public Student registerStudent(String name, String email, String phone,
                                   String roll, String password) throws Exception {
        Validator.requireNonEmpty(name, "Name");
        Validator.validateEmail(email);
        Validator.validatePassword(password);
        if (ds.findUserByEmail(email).isPresent())
            throw new DuplicateUserException("E-mail is already registered.");
        Student s = new Student(IdGenerator.nextId("USR"), name, email,
                PasswordUtil.createHash(password), phone, roll);
        ds.saveUser(s);
        ActivityLogger.log("New student registered: " + email);
        return s;
    }
}