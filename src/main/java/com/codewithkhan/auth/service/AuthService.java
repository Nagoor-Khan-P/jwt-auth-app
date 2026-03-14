package com.codewithkhan.auth.service;

import com.codewithkhan.auth.payload.request.LoginRequest;
import com.codewithkhan.auth.payload.request.SignupRequest;
import com.codewithkhan.auth.payload.response.JwtResponse;
import com.codewithkhan.auth.payload.response.MessageResponse;

public interface AuthService {
    JwtResponse authenticateUser(LoginRequest loginRequest);

    MessageResponse registerUser(SignupRequest signupRequest);
}
