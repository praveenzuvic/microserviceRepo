package com.example.micro.microservice.Repository;

import com.example.micro.microservice.model.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<User,String> {
    boolean existsByEmail( String email);
}
