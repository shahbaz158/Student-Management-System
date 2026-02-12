package com.hcl.poc.sms.auth.Service;

import com.hcl.poc.sms.auth.Entity.User;
import com.hcl.poc.sms.auth.Exception.UserExists;
import com.hcl.poc.sms.auth.Repository.UserRepository;
import com.hcl.poc.sms.auth.payload.LoginDto;
import com.hcl.poc.sms.auth.payload.UserDto;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private ModelMapper modelMapper;
    private UserRepository userRepository;
    private JWTService jwtService;

    public UserService(ModelMapper modelMapper, UserRepository userRepository, JWTService jwtService) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }


    User mapToEntity(UserDto userDto){
        User map = modelMapper.map(userDto, User.class);
        return map;
    }
    UserDto mapToDto(User user){
        UserDto map = modelMapper.map(user, UserDto.class);
        return map;
    }


    public UserDto createUser(UserDto dto) {
        User Saveuser = mapToEntity(dto);
        Optional<User> opUsername = userRepository.findByUsername(Saveuser.getUsername());
        if(opUsername.isPresent()){
            throw new UserExists("Username already exists");
        }
        Optional<User> opEmail = userRepository.findByEmail(Saveuser.getEmail());
        if(opEmail.isPresent()){
            throw new UserExists("Email already exists");
        }
        Optional<User> opMobile = userRepository.findByMobile(Saveuser.getMobile());
        if(opMobile.isPresent()){
            throw new UserExists("Mobile already exists");
        }
        Saveuser.setPassword(BCrypt.hashpw(Saveuser.getPassword(),BCrypt.gensalt(5)));
        User save = userRepository.save(Saveuser);
        UserDto userDto = mapToDto(save);
        return userDto;

    }

    public String verifyLogin(LoginDto loginDto){
        Optional<User> opUser = userRepository.findByUsername(loginDto.getUsername());
        if(opUser.isPresent()){
            User user =opUser.get();
            if(BCrypt.checkpw(loginDto.getPassword(),user.getPassword())){
                String token = jwtService.generateToken(user.getUsername(), user.getRole());
                return token;
            }
        }
        return null;

    }

}
