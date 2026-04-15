package com.example.rik.domain.identity.ports.in;

import com.example.rik.domain.identity.ports.in.comand.GetUsersCommand;
import com.example.rik.domain.identity.ports.in.response.UserDetails;

import java.util.List;

public interface GetUsersUseCase {

    List<UserDetails> getUsers(GetUsersCommand comand);
}
