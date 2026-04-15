package com.example.rik.application.web;


import com.example.rik.application.dto.hotspot_topology.CreateDomainRequestDto;
import com.example.rik.application.dto.hotspot_topology.CreateSiteRequestDto;
import com.example.rik.domain.hotspot_topology.ports.in.comand.CreateDomainComand;
import com.example.rik.domain.hotspot_topology.ports.in.comand.CreateSiteComand;
import com.example.rik.domain.hotspot_topology.ports.in.response.CreateDomainResponse;
import com.example.rik.domain.hotspot_topology.ports.in.response.CreateSiteResponse;
import com.example.rik.domain.hotspot_topology.ports.in.response.SiteDetails;
import com.example.rik.domain.hotspot_topology.services.HotspotTopologyService;
import com.example.rik.domain.identity.ports.in.comand.GetUsersCommand;
import com.example.rik.domain.identity.ports.in.comand.GrantToAWComand;
import com.example.rik.domain.identity.ports.in.response.UserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hotspots")

public class TopologieController {
    private final HotspotTopologyService hotspotService;

    @PostMapping("/domains/{domainId}/sites")
    ResponseEntity<CreateSiteResponse> createSite(@RequestBody @Valid CreateSiteRequestDto request,@PathVariable("domainId") UUID domainId){
        CreateSiteComand command = new CreateSiteComand(request.getName(), request.getLocation(),domainId);
        CreateSiteResponse response= hotspotService.createSite(command);
        System.out.println(response);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/domains")
    ResponseEntity<CreateDomainResponse> createDomain(@RequestBody @Valid CreateDomainRequestDto request){
        CreateDomainComand command = new CreateDomainComand(request.getName(), request.getUserId());
        CreateDomainResponse response= hotspotService.createDomain(command);
        System.out.println(response);
        return ResponseEntity.ok(response);


    }

    @GetMapping("/domains/{domainId}/sites")
    ResponseEntity<List<SiteDetails>> getAllSite(@PathVariable("domainId") UUID domainId){
        List<SiteDetails> response= hotspotService.getSite(domainId);
        System.out.println(response);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/domains")
    ResponseEntity<CreateDomainResponse> getAllDomain(@RequestBody @Valid CreateDomainRequestDto request){
        CreateDomainComand command = new CreateDomainComand(request.getName(), request.getUserId());
        CreateDomainResponse response= hotspotService.createDomain(command);
        System.out.println(response);
        return ResponseEntity.ok(response);
    }

}
