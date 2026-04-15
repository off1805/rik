package com.example.rik.domain.identity.ports.in.comand;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;


@AllArgsConstructor
@Getter
public class GrantToAWComand {
    private UUID userId;
}
