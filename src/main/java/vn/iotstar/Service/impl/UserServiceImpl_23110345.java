package vn.iotstar.Service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.iotstar.Service.UserService_23110345;
import vn.iotstar.entity.User_23110345;
import vn.iotstar.repository.UserRepository_23110345;

@Service
public class UserServiceImpl_23110345 implements UserService_23110345 {
	@Autowired
    private UserRepository_23110345 userRepository;

    @Override
    public User_23110345 authenticate(String email, String password) {
        Optional<User_23110345> user = userRepository.findByEmail(email);
        if (user.isPresent() && user.get().getPassword().equals(password) && user.get().getActive()) {
            return user.get();
        }
        return null;
    }
    @Override
    public Optional<User_23110345> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public Boolean register(User_23110345 userEntity) {
        try {
            Optional<User_23110345> existingUser = userRepository.findByEmail(userEntity.getEmail());
            if (existingUser.isPresent()) {
                return false;
            }
            
            if (userEntity.getUsername() == null || userEntity.getUsername().isEmpty()) {
                userEntity.setUsername(generateUsername(userEntity.getEmail()));
            }
            
            userEntity.setActive(true);
            userEntity.setAdmin(false);
            
            userRepository.save(userEntity);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Optional<User_23110345> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public User_23110345 updateUser(User_23110345 userEntity) {
        try {
            return userRepository.save(userEntity);
        } catch (Exception e) {
            return null;
        }
    }
    
    @Override
    public String generateUsername(String email) {
        String baseUsername = email.substring(0, email.indexOf('@'));
        String username = baseUsername;
        int counter = 1;
        
        // Ensure username is unique
        while (userRepository.findByUsername(username).isPresent()) {
            username = baseUsername + counter;
            counter++;
        }
        
        return username;
    }
}