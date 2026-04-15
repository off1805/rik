package com.example.rik.domain.identity.ports.in;

import com.example.rik.domain.identity.ports.in.comand.GrantToAWComand;

public interface GrantToAdminWifiUseCase {
    void grantToAW(GrantToAWComand comand);
}
