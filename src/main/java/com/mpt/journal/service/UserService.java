package com.mpt.journal.service;

import com.mpt.journal.model.UserModel;

public interface UserService {
    UserModel register(String username, String rawPassword, String role);
    UserModel findByUsername(String username);
}


