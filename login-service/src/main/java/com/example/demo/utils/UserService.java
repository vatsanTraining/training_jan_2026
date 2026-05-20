package com.example.demo.utils;

import com.example.demo.dto.RegistrationRequest;
import com.example.demo.exceptions.UserAlreadyExistsException;

public interface UserService {

    void registerNewUser(RegistrationRequest request) throws UserAlreadyExistsException;
}
