package com.example.production_ready_feature.service;

import com.example.production_ready_feature.dto.SignUpDto;
import com.example.production_ready_feature.dto.UserDto;
import com.example.production_ready_feature.entity.User;
import com.example.production_ready_feature.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.security.sasl.AuthenticationException;


@Service
@AllArgsConstructor
public class UserServiceImpl implements UserDetailsService {

    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    private ModelMapper modelMapper;


    @Override
    public User loadUserByUsername(String email) throws UsernameNotFoundException {
         return userRepository.findByEmail(email)
                 .orElseThrow(() -> new BadCredentialsException("Incorrect  Credential: " + email ));



    }

    public UserDto signUp(SignUpDto signUpDto) {
//       User user1 = userRepository.findUserByEmail(signUpDto.getEmail());
//           if(user1.isPresent()){
//            throw new UsernameNotFoundException("Username already exists");
//        }
       User toBeCreatedUser = modelMapper.map(signUpDto, User.class);
        toBeCreatedUser.setPassword(passwordEncoder.encode(toBeCreatedUser.getPassword()));
           User savedUser = userRepository.save(toBeCreatedUser);

        return modelMapper.map(savedUser, UserDto.class);
    }

    public User getUserByUserId(Integer userId) throws AuthenticationException {
        return userRepository.findById(userId).orElseThrow(() -> new AuthenticationException("User not found") {
        });
    }

    public User getUserByUserEmail(String email) throws AuthenticationException {
        return userRepository.findByEmail(email).orElseThrow(() -> new AuthenticationException("New User") {
        });
    }
}
