package com.hcl.poc.sms.auth.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ConfigClass {

    @Bean
    public ModelMapper getMapper(){
        return new ModelMapper();
    }

}
