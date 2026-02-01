package com.example.bookmilli.domain.booking.dao;

import com.example.bookmilli.domain.booking.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<Booking, Long> {

}
