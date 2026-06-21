package com.example.donationservice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/donations") // මේකෙන් තමයි URL එක හැදෙන්නේ
public class DonationController {

    private final List<Donation> donations = new ArrayList<>();
    private int nextId = 1;

    @PostMapping
    public ResponseEntity<Donation> createDonation(@RequestBody Donation donation) {
        donation.setId(nextId++);
        donations.add(donation);
        return new ResponseEntity<>(donation, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Donation>> getAllDonations() {
        return new ResponseEntity<>(donations, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Donation> getDonationById(@PathVariable int id) {
        for (Donation d : donations) {
            if (d.getId() == id) {
                return new ResponseEntity<>(d, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}