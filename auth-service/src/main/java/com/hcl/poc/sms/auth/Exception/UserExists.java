package com.hcl.poc.sms.auth.Exception;


public class UserExists extends RuntimeException{
    public UserExists(String message) {
        super(message);
    }
}
