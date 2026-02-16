package com.example.spring_boot_demo.controllers;

import com.example.spring_boot_demo.entity.UserEntity;
import com.example.spring_boot_demo.exceptions.ResourceNotFoundException;
import com.example.spring_boot_demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired // component scanning
    private UserRepository userRepository;
//    @GetMapping()
//    public String getUsers(){
//        return "Hello Sudharsan";
//    }

    @GetMapping()
    public List<UserEntity> getUsers(){
//        return Arrays.asList(
//                new User(1L,"John","john@gmail.com"),
//                new User(2L,"Mike","mike@gmail.com"),
//                new User(3L,"Ram","ram@gmail.com")
//                );
        return userRepository.findAll();
    }

    @PostMapping
    public UserEntity createUser(@RequestBody UserEntity user){
        return userRepository.save(user);
    }

//    @GetMapping("/{id}")
//    public Optional<UserEntity> getUserById(@PathVariable Long id){
//        return userRepository.findById(id); // return type of .findById() is Optional<UserEntity>
//        // when user exists with the passed id then {contains user details} else null will be returned
//    }
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id){
        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with this id: "+id)); // return type of .findById() is Optional<UserEntity>
        // when user exists with the passed id then {contains user details} else null will be returned
    }

    @PutMapping("/{id}")
    public UserEntity updateUser(@RequestBody UserEntity user,@PathVariable Long id){
        UserEntity userData = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User with the id: "+id+" doesn't exist"));
        userData.setName(user.getName());
        userData.setEmail(user.getEmail());
        return userRepository.save(userData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable long id ){
        UserEntity userData = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("The user with id: "+id+" not exists"));
        userRepository.delete(userData);
        return ResponseEntity.ok().build();
    }

}
