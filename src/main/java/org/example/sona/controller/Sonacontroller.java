package org.example.sona.controller;

import org.example.sona.dto.*;
import org.example.sona.entity.*;
import org.example.sona.security.JwtUtil;
import org.example.sona.service.SonaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class Sonacontroller {

    private final SonaService service;
    private final JwtUtil jwtUtil;

    public Sonacontroller(
            SonaService service,
            JwtUtil jwtUtil) {

        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/users/signup")
    public Users signup(
            @RequestBody UserRequest request){

        return service.signup(request);
    }

    @PostMapping("/users/login")
    public LoginResponse login(
            @RequestBody LogingRequest request){

        return service.login(request);
    }

    @PostMapping("/teacher/profile")
    public Teacher createTeacher(
            @RequestBody TeacherRequest request,
            @RequestHeader("Authorization")
            String header){

        String token =
                header.substring(7);

        String username =
                jwtUtil.extract_token(token);

        return service.createTeacherProfile(
                request,
                username
        );
    }

    @PostMapping("/marketing/profile")
    public Marketing createMarketing(
            @RequestBody MarketingRequest request,
            @RequestHeader("Authorization")
            String header){

        String token =
                header.substring(7);

        String username =
                jwtUtil.extract_token(token);

        return service.createMarketingProfile(
                request,
                username
        );
    }

    @GetMapping("/admin/users")
    public List<UserResponse> getAllUsers() {

        return service.getAllUsers();
    }
    
    @DeleteMapping("/admin/users/{id}")
    public String deleteUser(
            @PathVariable int id){

        return service.deleteUser(id);
    }


}