package com.example.bookmilli.domain.booking.dao;

import com.example.bookmilli.domain.booking.domain.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepo extends JpaRepository<Seat, Long> {
}
