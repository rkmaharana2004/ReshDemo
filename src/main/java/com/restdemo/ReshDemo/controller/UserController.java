package com.restdemo.ReshDemo.controller;

import com.restdemo.ReshDemo.dto.CreateUserDto;
import com.restdemo.ReshDemo.dto.UserDto;
import com.restdemo.ReshDemo.service.UserService;
import com.sun.net.httpserver.HttpsServer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@reqmaping(we use it so we don't have to give the prefix path repeatedly)
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers(){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.getAllUsers());

    }

    @GetMapping("/{id}")
    //@PathVariable is used to give a path variable in the request
    public ResponseEntity<UserDto> getUserById(@PathVariable String id){
        //Using Response entity we can give custom status codes
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(id));
        //return ResponseEntity.ok(userService.getUserById(id));
    }

    //we use @RequestBody to send body of the request in PostMapping
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody CreateUserDto createUserDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(createUserDto));

    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody CreateUserDto createUserDto , @PathVariable String id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(createUserDto,id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable String id){
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }

}
