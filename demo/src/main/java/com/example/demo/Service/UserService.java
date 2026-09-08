package com.example.demo.Service;

import com.example.demo.Model.User;
import com.example.demo.Repo.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired 
    private UserRepo userRepo;
    public User getUsers() {

        User user = new User(1L, "Ashwin", "ashwin15@gmail.com");
        return user;
    }

    public List<User> getListOfUsers(){
        
        
        return userRepo.findAll();
    }

    public List<User> createListUser(List<User> list){
        return userRepo.saveAll(list);
    }

    public User createUser(User user) {
        return userRepo.save(user);
    }

    public Optional<User> getUserById(Long id){
        return userRepo.findById(id);
    }
    /*
    public User getUserById(Long id){
        return userRepo.findById(id).orElse(null);
    }
     */

    public User updateUser(Long id, User updatedUser){
        User user1 = userRepo.findById(id).orElse(null);

        user1.setEmail(updatedUser.getEmail());
        user1.setName(updatedUser.getName());

        return userRepo.save(user1);
    }

    public User deleteUser(Long id){
        User user1 = userRepo.findById(id).orElse(null);
        userRepo.deleteById(id);

        return user1;
    }
}
