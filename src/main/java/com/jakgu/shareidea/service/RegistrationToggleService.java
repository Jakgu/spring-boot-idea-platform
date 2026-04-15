package com.jakgu.shareidea.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationToggleService {

    private boolean registrationEnabled = true;

    public boolean isEnabled() {
        return registrationEnabled;
    }

    public void setEnabled(boolean enabled) {
        this.registrationEnabled = enabled;
    }
}
