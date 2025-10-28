package org.example.finance_tracker.controller;

import lombok.AllArgsConstructor;
import org.example.finance_tracker.auth.AuthService;
import org.example.finance_tracker.dtos.ChangePasswordRequest;
import org.example.finance_tracker.dtos.RegisterUserRequest;
import org.example.finance_tracker.dtos.UserDto;
import org.example.finance_tracker.entities.Role;
import org.example.finance_tracker.mappers.UserMapper;
import org.example.finance_tracker.repositories.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {
    private final AuthService authService;
    private UserRepository userRepository;
    private UserMapper userMapper;
    private PasswordEncoder passwordEncoder;

//    @GetMapping()
//    public List<UserDto> getAllUsers(
//            @RequestParam(required = false,defaultValue = "") String sort
//    )
//    {
//        if(!Set.of("name", "email").contains(sort))
//        {
//            sort="name";
//        }
//        return userRepository.findAll(Sort.by(sort))
//                .   stream()
//                .map(userMapper::toDto)
//                .toList();
//
//    }

    @GetMapping("/me")
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long id)
    {
        var user = authService.getCurrentUser();
        return ResponseEntity.ok(userMapper.toDto(user));
    }

    @PostMapping
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserRequest request
    , UriComponentsBuilder builder)
    {
        if(userRepository.findByEmail(request.getEmail()).isPresent())
        {
            return ResponseEntity.badRequest().body(
                    Map.of("email", "A user with this email already exists")
            );
        }

        var user=userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
        var userDto = userMapper.toDto(user);
        var uri = builder.path("/user/{id}").buildAndExpand(user.getId()).toUri();
        return ResponseEntity.created(uri).body(userDto);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteUser(@PathVariable Long id)
//    {
//        var user=userRepository.findById(id).orElse(null);
//        if(user==null)
//        {
//            return ResponseEntity.notFound().build();
//        }
//
//        userRepository.delete(user);
//        return ResponseEntity.noContent().build();
//
//    }

    @PostMapping("/change_password")
    public ResponseEntity<Void>  changePassword(@PathVariable Long id,
                                                @RequestBody ChangePasswordRequest request)
    {
        var currUser=authService.getCurrentUser();
        if(currUser==null)
        {
            return ResponseEntity.notFound().build();
        }

        if(!passwordEncoder.matches(request.getOldPassword(),currUser.getPassword()))
        {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        currUser.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(currUser);

        return ResponseEntity.noContent().build();

    }


}
