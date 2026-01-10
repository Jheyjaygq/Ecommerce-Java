package com.example.demo.controller;

import com.example.demo.domain.user.AutheticationDto;
import com.example.demo.domain.user.LoginResponseDto;
import com.example.demo.domain.user.RegisterDto;
import com.example.demo.domain.user.User;
import com.example.demo.repositories.UserRepository;
import com.example.demo.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthenticationController {


    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TokenService tokenService;


    @PostMapping("/login")
    public ResponseEntity login(@RequestBody AutheticationDto data){
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.username(), data.password());

        var auth = this.authenticationManager.authenticate(usernamePassword);


        var token = tokenService.generateToken((User) auth.getPrincipal());


        return ResponseEntity.ok(new LoginResponseDto(token));
        }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody RegisterDto data){
        if (userRepository.findByusername(data.username()) != null){
            return ResponseEntity.badRequest().build();
        }
        String encryptPassword = new BCryptPasswordEncoder().encode(data.password());
        User user = new User(data.username(), encryptPassword, data.email(), data.role());
        userRepository.save(user);
        return ResponseEntity.ok().build();
    }




}
