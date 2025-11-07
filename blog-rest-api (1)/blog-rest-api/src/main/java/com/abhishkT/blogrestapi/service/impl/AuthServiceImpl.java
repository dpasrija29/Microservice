package com.abhishkT.blogrestapi.service.impl;

import com.abhishkT.blogrestapi.entity.Role;
import com.abhishkT.blogrestapi.entity.User;
import com.abhishkT.blogrestapi.payload.LoginDto;
import com.abhishkT.blogrestapi.payload.RegisterDto;
import com.abhishkT.blogrestapi.repository.RoleRepository;
import com.abhishkT.blogrestapi.repository.UserRepository;
import com.abhishkT.blogrestapi.security.JwtTokenProvider;
import com.abhishkT.blogrestapi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
@Service
public class AuthServiceImpl implements AuthService {


    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;


    @Override
    public String login(LoginDto loginDto) {
        Authentication authentication =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getUsernameOrEmail(),loginDto.getPassword()
        ));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token=jwtTokenProvider.generateToken(authentication);
        return token;
    }

    @Override
    public String register(RegisterDto registerDto) {
        //add a check for username exists in db
        if(userRepository.existsByUsername(registerDto.getUsername())){
            throw new RuntimeException("username is already exists");
        }
        if(userRepository.existsByEmail(registerDto.getEmail())){
            throw new RuntimeException("email is already exists");
        }
        //add a check for email exists in db
        //assign a role to the user
        User user =new User();
        user.setName(registerDto.getName());
        user.setUsername(registerDto.getUsername());
        user.setEmail(registerDto.getEmail());

        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        //        Role role1 = new Role();
//        role1.setName("USER");
//        roleRepository.save(role1);
        Set<Role> roles =new HashSet<>();
        Role userRole =roleRepository.findByName("USER").get();
        roles.add(userRole);
        user.setRole(roles);
        userRepository.save(user);
        //save the user in db
        return "user saved successfully";
    }
}
