package com.teamflow.teamflow_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.teamflow.teamflow_api.dto.UserRequest;
import com.teamflow.teamflow_api.exception.ResourceNotFoundException;
import com.teamflow.teamflow_api.model.User;
import com.teamflow.teamflow_api.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository)
        {
            this.userRepository=userRepository;
        }
    
    public User createUser(UserRequest request){

        String email=request.email().trim().toLowerCase();
        if(this.userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("Email already registered");
        }
        User user=new User(request.name(),request.email(),request.role());
        return this.userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return this.userRepository.findAll();
    }

     public User getUserById(String id) {
        return this.userRepository.findById(id)
        .orElseThrow(()-> new ResourceNotFoundException("User not found with id: " + id));
     }

     public User updateUser(String id, UserRequest request) {

        User user = getUserById(id);

        String email = request.email().trim().toLowerCase();

        userRepository.findByEmail(email)
            .filter(existing -> !existing.getId().equals(id))
            .ifPresent(existing -> {
                throw new IllegalArgumentException(
                    "Email already registered"
                );
            });

        user.setName(request.name().trim());
        user.setEmail(email);
        user.setRole(request.role());

        return userRepository.save(user);
    }

    public void deleteUser(String id) {

        User user = getUserById(id);

        userRepository.delete(user);
    }

}
