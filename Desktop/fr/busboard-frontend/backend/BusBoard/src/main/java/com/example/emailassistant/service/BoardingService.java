package com.example.emailassistant.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.emailassistant.dtos.BoardingResponse;
import com.example.emailassistant.dtos.BookingRequest;

@Service
public class BoardingService {

    private int extractSeatNumber(String seat) {
        
        return Integer.parseInt(seat.replaceAll("[^0-9]", ""));
    }

    private int getMaxSeat(List<String> seats) {
        int max = 0;
        for (String seat : seats) {
            max = Math.max(max, extractSeatNumber(seat));
        }
        return max;
    }

    public List<BoardingResponse> generateBoardingSequence(List<BookingRequest> bookings) {

        
        bookings.sort((b1, b2) -> {
            int maxSeat1 = getMaxSeat(b1.getSeats());
            int maxSeat2 = getMaxSeat(b2.getSeats());

            if (maxSeat1 != maxSeat2) {
                return maxSeat2 - maxSeat1;
            }
            return b1.getBookingId() - b2.getBookingId();
        });

        List<BoardingResponse> response = new ArrayList<>();
        int seq = 1;

        for (BookingRequest booking : bookings) {
            response.add(new BoardingResponse(seq++, booking.getBookingId()));
        }

        return response;
    }
}