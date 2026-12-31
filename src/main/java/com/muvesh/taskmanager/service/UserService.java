package com.muvesh.taskmanager.service;

import com.muvesh.taskmanager.dto.CreateUserDto;
import com.muvesh.taskmanager.dto.LoginRequestDto;
import com.muvesh.taskmanager.dto.UserDto;
import com.muvesh.taskmanager.entity.User;
import com.muvesh.taskmanager.exception.InvalidCredentialsException;
import com.muvesh.taskmanager.exception.ResourceNotFoundException;
import com.muvesh.taskmanager.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDto createUser(CreateUserDto createUserDto) {

        User user = new User();

        user.setName(createUserDto.getName());
        user.setEmail(createUserDto.getEmail());
        user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));

        User savedUser = userRepository.save(user);

        UserDto userDto = new UserDto();

        userDto.setId(savedUser.getId());
        userDto.setName(savedUser.getName());
        userDto.setEmail(savedUser.getEmail());

        return userDto;

    }

    public Optional<UserDto> getUserById(Long id) {
        return userRepository.findById(id)
        .map(user -> {
            UserDto userDto = new UserDto();

            userDto.setId(user.getId());
            userDto.setName(user.getName());
            userDto.setEmail(user.getEmail());

            return userDto;
        });

    }

    public UserDto login(LoginRequestDto loginRequestDto) {

        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if(!passwordEncoder.matches(
                loginRequestDto.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException("Invalid email or password");
        }
        UserDto userDto = new UserDto();

        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());

        return userDto;
    }
}
