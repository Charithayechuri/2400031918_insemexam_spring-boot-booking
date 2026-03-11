package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Add Booking (POST)
    public Booking addBooking(Booking booking) {
        if (booking.getBookingId() == 0) {
            throw new IllegalArgumentException("Booking ID must be provided manually and must not be null/zero.");
        }
        if (bookingRepository.existsById(booking.getBookingId())) {
            throw new IllegalArgumentException("Booking with ID " + booking.getBookingId() + " already exists.");
        }
        return bookingRepository.save(booking);
    }

    // Delete Booking (DELETE)
    public String deleteBooking(int bookingId) {
        if (!bookingRepository.existsById(bookingId)) {
            throw new IllegalArgumentException("Booking with ID " + bookingId + " not found.");
        }
        bookingRepository.deleteById(bookingId);
        return "Booking with ID " + bookingId + " deleted successfully.";
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    public Optional<Booking> getBookingById(int bookingId) {
        return bookingRepository.findById(bookingId);
    }
}
