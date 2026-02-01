package com.example.bookmilli.domain.booking.application;

import com.example.bookmilli.domain.booking.dao.BookingRepo;
import com.example.bookmilli.domain.booking.dao.SeatRepo;
import com.example.bookmilli.domain.booking.dao.UserRepo;
import com.example.bookmilli.domain.booking.domain.Booking;
import com.example.bookmilli.domain.booking.domain.Seat;
import com.example.bookmilli.domain.booking.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepo bookingRepo;
    private final SeatRepo seatRepo;
    private final UserRepo userRepo;

    @Transactional
    public Long reserve(Long userId, Long seatId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Seat seat = seatRepo.findByIdWithLock(seatId).orElseThrow(() -> new IllegalArgumentException("Seat not found"));

        Booking createBooking = Booking.createBooking(user, seat);
        bookingRepo.save(createBooking);

        return createBooking.getId();

    }
}
