package kh.com.kshrd.demojpahibernate03.controller;

import kh.com.kshrd.demojpahibernate03.model.User;
import kh.com.kshrd.demojpahibernate03.model.UserProfile;
import kh.com.kshrd.demojpahibernate03.model.request.UserRequest;
import kh.com.kshrd.demojpahibernate03.model.response.UserResponse;
import kh.com.kshrd.demojpahibernate03.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repository;

    @PostMapping
    public UserResponse createUser (@RequestBody UserRequest userRequest) {
        User user = userRequest.toEntity();

        UserProfile userProfile = userRequest.getUserProfileRequest().toEntity();
        userProfile.setUser(user);
        user.setUserProfile(userProfile);

       return repository.save(user).toResponse();
    }

}