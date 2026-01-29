package com.example.bookmilli.domain.booking.dao;

import com.example.bookmilli.domain.booking.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
