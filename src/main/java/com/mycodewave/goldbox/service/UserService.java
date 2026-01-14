package com.mycodewave.goldbox.service;

import com.mycodewave.goldbox.controller.DTO.CreateUserDTO;
import com.mycodewave.goldbox.controller.DTO.UpdateUserDTO;
import com.mycodewave.goldbox.model.User;
import com.mycodewave.goldbox.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UUID createUser(CreateUserDTO createUserDTO){
        //DTO -> Entity
        User entity = new User(
                null,
                createUserDTO.username(),
                createUserDTO.email(),
                createUserDTO.password(),
                Instant.now(),
                null
        );

        var userSaved =  userRepository.save(entity);
        return userSaved.getUserId();
    }

    public Optional<User> getUserById(String userId){
        return userRepository.findById(UUID.fromString(userId));
    }

    public List<User> listUsers() {
        return userRepository.findAll();
    }

    public void updateUserById(String userId, UpdateUserDTO updateUserDTO){
        var id = UUID.fromString(userId);
        var userFound = userRepository.findById(id);

        if(userFound.isPresent()){
            var user = userFound.get();

            if(updateUserDTO.username() != null){
                user.setUsername(updateUserDTO.username());
            }
            if(updateUserDTO.password() != null){
                user.setPassword(updateUserDTO.password());
            }

            userRepository.save(user);
        }
    }

    public void deleteUserById(String userId){
        var id = UUID.fromString(userId);
        var userFound =  userRepository.findById(id);

        if(userFound.isPresent()){
            userRepository.deleteById(id);
        }
    }
}
