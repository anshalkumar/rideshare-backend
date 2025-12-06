package org.example.rideshare.controller;

import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.service.RideService;
import org.example.rideshare.util.SecurityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    @Autowired
    private RideService rideService;

    @Autowired
    private SecurityUtil securityUtil;

    @GetMapping("/rides")
    public ResponseEntity<List<RideResponse>> getUserRides() {
        String userId = securityUtil.getCurrentUser().getId();
        List<RideResponse> rides = rideService.getUserRides(userId);
        return ResponseEntity.ok(rides);
    }
}

