package com.cognizant.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private UserRepository repository;
    
    public UserService(UserRepository repository) {
        this.repository = repository;
    }
    
    public String getUserInfo(int id) {
        logger.debug("Fetching info for user ID: {}", id);
        String name = repository.findNameById(id);
        if (name == null) {
            logger.warn("User ID {} not found", id);
            return "Unknown User";
        }
        return "User: " + name;
    }
}
