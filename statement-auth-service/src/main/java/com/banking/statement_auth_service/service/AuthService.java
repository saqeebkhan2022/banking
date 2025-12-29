package com.banking.statement_auth_service.service;

import com.banking.statement_auth_service.dto.LoginRequest;
import com.banking.statement_auth_service.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}
