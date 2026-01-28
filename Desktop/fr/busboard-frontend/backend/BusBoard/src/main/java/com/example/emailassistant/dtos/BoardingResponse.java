package com.example.emailassistant.dtos;

public class BoardingResponse {

    private int sequence;
    private int bookingId;

    public BoardingResponse(int sequence, int bookingId) {
        this.sequence = sequence;
        this.bookingId = bookingId;
    }

    public int getSequence() {
        return sequence;
    }

    public int getBookingId() {
        return bookingId;
    }
}
