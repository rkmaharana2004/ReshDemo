package com.restdemo.ReshDemo.service;

import com.restdemo.ReshDemo.dto.CreateUserDto;
import com.restdemo.ReshDemo.dto.UserDto;
import com.restdemo.ReshDemo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;


    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers(){
        return this.userRepository.findAll();

    }

    public UserDto getUserById(String id) {
        return this.userRepository.findById(id);
    }

    public UserDto createUser(CreateUserDto createUserDto){
        return userRepository.save(createUserDto);
    }

    public UserDto updateUser(CreateUserDto createUserDto , String id){
        return this.userRepository.updateUserById(createUserDto , id);
    }

    public void deleteUserById(String id){
        userRepository.deleteById(id);
    }
}
