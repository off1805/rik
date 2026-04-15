package com.example.rik.application.dto.hotspot_topology;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.UUID;

@Getter
public class CreateSiteRequestDto {

    @NotNull
    private String name;
    @NotNull
    private String location;

}
