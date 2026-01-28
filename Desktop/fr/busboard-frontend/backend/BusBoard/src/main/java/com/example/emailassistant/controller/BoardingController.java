package com.example.emailassistant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.emailassistant.dtos.BoardingResponse;
import com.example.emailassistant.dtos.BookingRequest;
import com.example.emailassistant.service.BoardingService;

@CrossOrigin(origins = "http://localhost:5173")

@RestController
@RequestMapping("/api")
public class BoardingController {

    @Autowired
    private BoardingService boardingService;

    @PostMapping("/boarding-sequence")
    public List<BoardingResponse> getBoardingSequence(
            @RequestBody List<BookingRequest> bookings) {

        return boardingService.generateBoardingSequence(bookings);
    }
}
