package com.example.donationservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {
    private final List<Campaign> campaigns = new ArrayList<>();
    private int nextId = 1;

    @PostMapping
    public ResponseEntity<Campaign> createCampaign(@RequestBody Campaign campaign) {
        campaign.setId(nextId++);
        campaigns.add(campaign);
        return new ResponseEntity<>(campaign, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Campaign>> getAllCampaigns() {
        return new ResponseEntity<>(campaigns, HttpStatus.OK);
    }
}