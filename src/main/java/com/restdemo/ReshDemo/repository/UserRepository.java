package com.restdemo.ReshDemo.repository;

import com.restdemo.ReshDemo.dto.CreateUserDto;
import com.restdemo.ReshDemo.dto.UserDto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Repository
public class UserRepository {
    List<UserDto> users = new ArrayList<>();
    public UserRepository(){
        users.add(new UserDto(UUID.randomUUID().toString(),"Rupesh", "rk@gmail.com"));
        users.add(new UserDto(UUID.randomUUID().toString(),"Rupesh", "rk@gmail.com"));
        users.add(new UserDto(UUID.randomUUID().toString(),"Rupesh", "rk@gmail.com"));
    }
    public List<UserDto> findAll(){
        return this.users;
    }

    public UserDto findById(String id) {
        for(UserDto user : users){
            if(Objects.equals(user.getId(), id)){
                return user;
            }

        }
        return null;
    }

    public UserDto save(CreateUserDto createUserDto) {
        UserDto user = new UserDto(UUID.randomUUID().toString(),
                createUserDto.getName(),
                createUserDto.getEmail());
        users.add(user);
        return user;
    }

    public UserDto updateUserById(CreateUserDto createUserDto, String id) {
        for(UserDto user : users){
            if(Objects.equals(user.getId(), id)){
                user.setName(createUserDto.getName());
                user.setEmail(createUserDto.getEmail());
            }
            return user;
        }
        return null;
    }

    public void deleteById(String id) {
//        for(UserDto user : users){
//            if(Objects.equals(user.getId(),id)){
//                users.remove(user);
//            }
//        }
        users.removeIf(UserDto-> UserDto.getId().equals(id));


    }
}
