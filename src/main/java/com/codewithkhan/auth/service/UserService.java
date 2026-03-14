package com.codewithkhan.auth.service;

import com.codewithkhan.auth.payload.request.ProfileUpdateRequest;
import com.codewithkhan.auth.payload.response.UserResponse;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {
    UserResponse getUserProfile(String username);

    UserResponse updateProfile(String username, ProfileUpdateRequest request, MultipartFile image);
}
