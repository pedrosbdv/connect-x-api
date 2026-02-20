package com.connectx.connectx_api.service;

import com.connectx.connectx_api.exceptions.UserNotFoundException;
import com.connectx.connectx_api.model.User;
import com.connectx.connectx_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final UserRepository userRepository;

    public User addUser(User user) {

        return Optional.of(user).filter(c -> !userRepository.existsByEmail(c.getEmail()))
                .map(userRepository :: save)
                .orElseThrow(() -> new UserNotFoundException(" CPF "  + user.getEmail() + " ja existente"));
    }

}
