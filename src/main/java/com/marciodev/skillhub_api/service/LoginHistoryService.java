package com.marciodev.skillhub_api.service;

import com.marciodev.skillhub_api.entity.LoginHistory;
import com.marciodev.skillhub_api.repository.LoginHistoryRepository;
import com.marciodev.skillhub_api.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class LoginHistoryService {

    private final LoginHistoryRepository loginHistoryRepository;


    public void save(CustomUserDetails customUserDetails, String acessoToken) {
        LoginHistory loginHistory = new LoginHistory();
        loginHistory.setEmail(customUserDetails.getUsername());
        loginHistory.setAcessToken(acessoToken);
        loginHistoryRepository.save(loginHistory);
    }
}

