package com.example.micro.microservice.Service;


import com.example.micro.microservice.Dto.RegisterRequest;
import com.example.micro.microservice.Dto.UserResponse;
import com.example.micro.microservice.Repository.UserRepository;
import com.example.micro.microservice.model.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {


    private  final UserRepository repo;

    public UserResponse register( RegisterRequest request) {

        if(repo.existsByEmail(request.getEmail())){
            throw  new RuntimeException("Email  already  exists");
        }
        User user = new User();

       user.setEmail(request.getEmail());
       user.setPassword(request.getPassword());
       user.setFirstName(request.getFirstName());
       user.setLastName(request.getLastName());

      User  savedUser = repo.save(user);
      UserResponse  userResponse = new UserResponse();

       userResponse.setId(savedUser.getId());
       userResponse.setEmail(savedUser.getEmail());
       userResponse.setPassword(savedUser.getPassword());
       userResponse.setLastName(savedUser.getLastName());
       userResponse.setFirstName(savedUser.getFirstName());
       userResponse.setCreateAt(savedUser.getCreateAt());
       userResponse.setUpdateAt(savedUser.getUpdateAt());

       return  userResponse;
    }


    public  UserResponse getUserProfile(String userId) {

        User user  = repo.findById(userId).orElseThrow(()->new RuntimeException("User Not Found"));
        UserResponse  userResponse = new UserResponse();

        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setPassword(user.getPassword());
        userResponse.setLastName(user.getLastName());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setCreateAt(user.getCreateAt());
        userResponse.setUpdateAt(user.getUpdateAt());

        return  userResponse;
    }
}
