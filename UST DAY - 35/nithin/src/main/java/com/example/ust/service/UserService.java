package com.example.ust.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ust.model.User;
import com.example.ust.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;


    public User createUserwithBook(User user){
               return userRepository.save(user);
    }
   
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    public User UpdateOrCreateUser(User user){
        if(user.getId()!=null && userRepository.existsById(user.getId())){
            return userRepository.save(user);
        }
        return null;
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public List<User> getUsersByNameOrId(String name, Long Id) {
        return userRepository.findByNameOrId(name, Id);
    }
}