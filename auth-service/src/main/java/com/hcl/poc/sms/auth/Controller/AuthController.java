package com.hcl.poc.sms.auth.Controller;

import com.hcl.poc.sms.auth.Service.UserService;
import com.hcl.poc.sms.auth.payload.JwtToken;
import com.hcl.poc.sms.auth.payload.LoginDto;
import com.hcl.poc.sms.auth.payload.UserDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> creatUser(@RequestBody UserDto dto){

        dto.setRole("ROLE_USER");
        UserDto user = userService.createUser(dto);
        return new ResponseEntity(user, HttpStatus.CREATED);
    }
    @PostMapping("/teacher/sing-up")
    public ResponseEntity<?> createTeacher(

            @RequestBody UserDto dto
    ){

        dto.setRole("ROLE_TEACHER");
        UserDto user = userService.createUser(dto);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }


    @PostMapping ("/login")
    public ResponseEntity<?> login(
          @RequestBody LoginDto loginDto
    ){
        String  token = userService.verifyLogin(loginDto);
        JwtToken jwttoken = new JwtToken();
        jwttoken.setToken(token);
        jwttoken.setType("JWT");
        if(token!=null){
            return new ResponseEntity<>(jwttoken, HttpStatus.OK);
        }
        return new ResponseEntity<>("Invalid Token", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
