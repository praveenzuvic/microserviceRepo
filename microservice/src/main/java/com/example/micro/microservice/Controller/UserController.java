package com.example.micro.microservice.Controller;


import com.example.micro.microservice.Dto.RegisterRequest;
import com.example.micro.microservice.Dto.UserResponse;
import com.example.micro.microservice.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private  final UserService userService;


    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserProfile(@PathVariable String userId){
        return  ResponseEntity.ok(userService.getUserProfile(userId));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse>  register(@Valid  @RequestBody RegisterRequest request ){
        return  ResponseEntity.ok(userService.register(request));
    }
}
