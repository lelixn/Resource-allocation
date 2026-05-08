package com.rms.backend.service;

import com.rms.backend.dao.UserDao;
import com.rms.backend.model.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserDao userDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(String username, String password) {

        System.out.println("Register called: " + username);

        String hashedPassword = passwordEncoder.encode(password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setRole("EMPLOYEE");

        userDao.save(user);
    }

    public boolean login(String username, String password) {
        try {
            User user = userDao.findByUsername(username);
            return passwordEncoder.matches(password, user.getPassword());
        } catch (Exception e) {
            return false;
        }
    }

    public User getByUsername(String username) {
        try {
            return userDao.findByUsername(username);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }

}